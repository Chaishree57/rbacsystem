package com.chaya.rbacsystem.security;

import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.chaya.rbacsystem.entity.User;

import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    public String generateToken(User user) {

        String role = user.getRoles()
                .stream()
                .findFirst()
                .get()
                .getName();

        return Jwts.builder()

                .setSubject(user.getEmail())

                .claim("role", role)

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(System.currentTimeMillis() + expiration)
                )

                .signWith(
                        SignatureAlgorithm.HS256,
                        secret.getBytes()
                )

                .compact();
    }

    public String extractEmail(String token) {

        Claims claims = Jwts.parser()

                .setSigningKey(secret.getBytes())

                .parseClaimsJws(token)

                .getBody();

        return claims.getSubject();
    }

    public boolean validateToken(String token) {

        try {

            Jwts.parser()

                    .setSigningKey(secret.getBytes())

                    .parseClaimsJws(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }
}