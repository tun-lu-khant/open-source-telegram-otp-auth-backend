package com.tunlukhant.adapters.outgoing.repository;

import com.tunlukhant.core.domain.OtpVerification;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Repository
interface SpringDataOtpRepository extends ReactiveCrudRepository<OtpVerification, Long> {
    Mono<OtpVerification> findFirstByPhoneNumberAndOtpCodeAndExpiresAtAfterOrderByExpiresAtDesc(
            String phone, String code, LocalDateTime now
    );
    Mono<Void> deleteAllByPhoneNumber(String phone);
}
