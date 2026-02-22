package com.bhushan.ecommerce.api_gateway.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class JwtService {


    @Value("${jwt.secretKey}")	///this will come from application.propeties file
    private String jwtSecretKey;

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public Long getUserIdFromToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey()) // it will verify the
                .build()
                .parseSignedClaims(token) // it will validate the token
                .getPayload();
        return Long.valueOf(claims.getSubject());
    }

    public List<String> getUserRoleFromToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey()) // it will verify the
                .build()
                .parseSignedClaims(token) // it will validate the token
                .getPayload();
        return claims.get("roles", List.class);
    }
}
