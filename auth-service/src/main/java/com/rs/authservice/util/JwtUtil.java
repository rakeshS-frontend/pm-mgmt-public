package com.rs.authservice.util;

import com.rs.authservice.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import io.jsonwebtoken.security.WeakKeyException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

@Component
public class JwtUtil {
    private Key secretKey;

    public JwtUtil(@Value("${jwt.secretKey}") String key){
        try {
            byte[] keyBytes = Base64.getDecoder()
                    .decode(key.getBytes(StandardCharsets.UTF_8));
            this.secretKey = Keys.hmacShaKeyFor(keyBytes);
        } catch (WeakKeyException e) {
            throw new IllegalArgumentException("Invalid JWT secret key", e);

        }

    }


    public String generateToken(User user) {

        final HashMap<String, String> claims = new HashMap<>() {{
            put("name", user.getEmail());
            put("id", user.getId().toString());
            put("password", user.getPassword());
        }};

        String token = Jwts.builder().claims(claims)
                .subject(user.getEmail())
                .signWith(secretKey)
                .issuer("LOVELY RGV")
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 2)) // 10 hours
                .compact();


        return token;
    }

    public  boolean validateToken(String token){
        try {
            Jws<Claims> claimsJws = Jwts.parser().verifyWith((SecretKey) secretKey)
                    .build()
                    .parseSignedClaims(token);
            return true;
        }  catch (SignatureException e) {
            throw new JwtException("Invalid JWT signature");
        } catch (JwtException e) {
            throw new JwtException("Invalid JWT");
        }
    }


}
