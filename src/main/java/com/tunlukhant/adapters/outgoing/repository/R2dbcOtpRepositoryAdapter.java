package com.tunlukhant.adapters.outgoing.repository;

import com.tunlukhant.core.domain.OtpVerification;
import com.tunlukhant.core.ports.outbound.OtpRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class R2dbcOtpRepositoryAdapter implements OtpRepositoryPort {

    private final SpringDataOtpRepository repository;

    @Override
    public Mono<OtpVerification> save(OtpVerification otp) {
        return repository.save(otp);
    }

    @Override
    public Mono<OtpVerification> findValidOtp(String phoneNumber, String code, LocalDateTime now) {
        return repository.findFirstByPhoneNumberAndOtpCodeAndExpiresAtAfterOrderByExpiresAtDesc(phoneNumber, code, now);
    }

    @Override
    public Mono<Void> deleteAllByPhoneNumber(String phoneNumber) {
        return repository.deleteAllByPhoneNumber(phoneNumber);
    }
}
