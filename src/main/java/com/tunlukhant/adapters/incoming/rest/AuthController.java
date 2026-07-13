package com.tunlukhant.adapters.incoming.rest;

import com.tunlukhant.adapters.incoming.dto.AuthResponseDto;
import com.tunlukhant.adapters.incoming.dto.OtpRequestDto;
import com.tunlukhant.adapters.incoming.dto.VerifyRequestDto;
import com.tunlukhant.core.ports.inbound.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @GetMapping()
    public String authTest() {
        return "Auth API is working fine!!";
    }

//    @PostMapping("/request-otp")
//    public Mono<String> requestOtp(@RequestBody OtpRequestDto requestDto) {
//        return authService.requestOtp(requestDto).thenReturn("Verification token successfully dispatched to requested channel.");
//    }

    @PostMapping("/verify-otp")
    public Mono<AuthResponseDto> verifyOtp(@RequestBody VerifyRequestDto requestDto) {
        return authService.verifyOtp(requestDto);
    }
}
