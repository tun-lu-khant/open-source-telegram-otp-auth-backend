package com.tunlukhant.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtProvider {

    private final String secret = "Znh6OW80bU52RndzN3AxbFFrUjJYclRBN3ZHNXpDYmNxNGRtUzhVbks5SjBMbXk2VzNoUGExRHI0dVZzY05wTTVrVGpXbTh6S0ZBNg==";
    private final SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
    private final long validityInMilliseconds = 86400000;

    public String generateToken(String phoneNumber, String userId) {
        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds);
        return Jwts.builder()
                .subject(phoneNumber)
                .claim("userId", userId)
                .issuedAt(now)
                .expiration(validity)
                .signWith(key)
                .compact();
    }
}
