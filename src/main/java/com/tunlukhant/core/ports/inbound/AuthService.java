package com.tunlukhant.core.ports.inbound;

import com.tunlukhant.adapters.incoming.dto.AuthResponseDto;
import com.tunlukhant.adapters.incoming.dto.OtpRequestDto;
import com.tunlukhant.adapters.incoming.dto.VerifyRequestDto;
import reactor.core.publisher.Mono;

public interface AuthService {
    Mono<Void> requestOtp(OtpRequestDto request);
    Mono<AuthResponseDto> verifyOtp(VerifyRequestDto request);
}
