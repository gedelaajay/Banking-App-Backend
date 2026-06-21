package com.example.Banking.App.Backend.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {



        private final SecretKey key =
                Keys.hmacShaKeyFor(
                        "mySecretKeyForBankingApplicationJwtToken2026"
                                .getBytes());

        public String generateToken(String email) {

            return Jwts.builder()
                    .subject(email)
                    .issuedAt(new Date())
                    .expiration(
                            new Date(
                                    System.currentTimeMillis()
                                            + 86400000
                            )
                    )
                    .signWith(key)
                    .compact();
        }

        public String extractEmail(
                String token) {

            return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        }

        public boolean validateToken(
                String token,
                String email) {

            return extractEmail(token)
                    .equals(email);
        }
    }

