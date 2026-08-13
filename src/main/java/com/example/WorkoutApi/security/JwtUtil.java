package com.example.WorkoutApi.security;

import org.springframework.stereotype.Component;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;

@Component
public class JwtUtil {
    private final String SECRET = "workout-api-chave-secreta-super-longa-para-assinar-tokens-jwt-2026";
    private final long EXPIRATION = 1000 * 60 * 60 * 2;

    private SecretKey getKey(){
        return
    }
}
