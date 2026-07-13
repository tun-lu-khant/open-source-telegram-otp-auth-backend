package com.tunlukhant.core.service;

import com.tunlukhant.adapters.incoming.dto.AuthResponseDto;
import com.tunlukhant.adapters.incoming.dto.OtpRequestDto;
import com.tunlukhant.adapters.incoming.dto.VerifyRequestDto;
import com.tunlukhant.core.domain.OtpVerification;
import com.tunlukhant.core.domain.User;
import com.tunlukhant.core.ports.inbound.AuthService;
import com.tunlukhant.core.ports.outbound.NotificationPort;
import com.tunlukhant.core.ports.outbound.OtpRepositoryPort;
import com.tunlukhant.core.ports.outbound.UserRepositoryPort;
import com.tunlukhant.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepositoryPort userRepository;
    private final OtpRepositoryPort otpRepository;
    private final NotificationPort notificationPort;
    private final JwtProvider jwtProvider;

    @Override
    @Transactional
    public Mono<Void> requestOtp(OtpRequestDto request) {
        String cleanPhone = request.getPhoneNumber().trim();
        String generatedCode = String.format("%06d", new Random().nextInt(999999));

        OtpVerification otp = new OtpVerification();
        otp.setPhoneNumber(cleanPhone);
        otp.setOtpCode(generatedCode);
        otp.setExpiresAt(LocalDateTime.now().plusMinutes(5));

        return otpRepository.deleteAllByPhoneNumber(cleanPhone)
                .then(otpRepository.save(otp))
                .flatMap(saved -> notificationPort.sendOtpNotification(
                        request.getChannel(),
                        request.getTelegramChatId(),
                        generatedCode
                ));
    }

    @Override
    @Transactional
    public Mono<AuthResponseDto> verifyOtp(VerifyRequestDto request) {
        String cleanPhone = request.getPhoneNumber().trim();

        return otpRepository.findValidOtp(cleanPhone, request.getOtpCode().trim(), LocalDateTime.now())
                .switchIfEmpty(Mono.error(new RuntimeException("Invalid credentials or verification expired.")))
                .flatMap(validOtp -> otpRepository.deleteAllByPhoneNumber(cleanPhone).thenReturn(validOtp))
                .then(userRepository.findByPhoneNumber(cleanPhone)
                        .switchIfEmpty(Mono.defer(() -> {
                            User newUser = new User();
                            newUser.setPhoneNumber(cleanPhone);
                            newUser.setTrustScore(50);
                            return userRepository.save(newUser);
                        })))
                .map(user -> {
                    String token = jwtProvider.generateToken(user.getPhoneNumber(), user.getId().toString());
                    return new AuthResponseDto(token, "Bearer");
                });
    }
}
