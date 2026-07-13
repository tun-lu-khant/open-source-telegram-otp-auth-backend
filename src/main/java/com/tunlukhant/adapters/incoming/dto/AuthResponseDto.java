package com.tunlukhant.adapters.incoming.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDto {
    private String accessToken;

    private String tokenType;
}
