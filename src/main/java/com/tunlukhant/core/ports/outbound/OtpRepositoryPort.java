package com.tunlukhant.core.ports.outbound;

import com.tunlukhant.core.domain.OtpVerification;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

public interface OtpRepositoryPort {

    Mono<OtpVerification> save(OtpVerification otp);
    Mono<OtpVerification> findValidOtp(String phoneNumber, String code, LocalDateTime now);
    Mono<Void> deleteAllByPhoneNumber(String phoneNumber);
}
