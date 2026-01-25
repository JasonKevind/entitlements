package com.entitlements.articles.security;

import java.security.Key;
import java.util.Date;
import org.springframework.stereotype.Component;
import com.entitlements.articles.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    // 🔐 MUST be Base64 encoded & >= 256 bits
    private static final String SECRET =
            "bXlTdXBlclNlY3JldEtleUZvckFCQUNQb2xpY3lFbmdpbmUxMjM0NTY=";
            // example: echo -n "mySuperSecretKeyForABACPolicyEngine123456" | base64

    private static final long EXPIRY = 1000 * 60 * 60; // 1 hour

    private final Key key;

    public JwtUtil() {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET));
    }

    public String generateToken(UserEntity user) {
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("role", user.getRole())
                .claim("country", user.getCountry())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRY))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims parse(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getKey() {
        return key;
    }
}
