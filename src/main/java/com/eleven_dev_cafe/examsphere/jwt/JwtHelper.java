package com.eleven_dev_cafe.examsphere.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtHelper {
    @Value("${jwt.secret.key}")
    private String SECRET_KEY;

    @Value("${jwt.expiration.time}")
    private long EXPIRATION_TIME;

    // Generate JWT token based on the authentication object
    public String generateToken(Authentication authentication) {
        Map<String, Object> claims = new HashMap<>();

        if(!authentication.getAuthorities().isEmpty()){
            claims.put("role", authentication.getAuthorities().iterator().next().getAuthority());
        }

        return createToken(claims, authentication.getName());
    }

    private String createToken(Map<String, Object> claims, String name) {
        return Jwts.builder()
                .subject(name)
                .claims(claims)
                .header().empty().add("typ", "JWT")
                .add("issuer", "ExamSphere")
                .add("audience", "ExamSphereUsers")
                .and()
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSecreteKey())
                .compact();
    }

    private SecretKey getSecreteKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    // Validate the JWT token
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Extract username from the JWT token
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSecreteKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }
}
