package com.tunlukhant.core.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@Table("otp_verifications")
public class OtpVerification {
    @Id
    private Long id;

    private String phoneNumber;

    private String otpCode;

    private LocalDateTime expiresAt;
}
