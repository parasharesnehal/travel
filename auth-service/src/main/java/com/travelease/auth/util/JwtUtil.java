package com.travelease.auth.util;

import com.travelease.auth.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${security.jwt.secret}") private String secret;
    @Value("${security.jwt.expiry-ms}") private long expiryMs;
    private SecretKey key(){ return Keys.hmacShaKeyFor(secret.getBytes()); }
    public String generateToken(User user){
        return Jwts.builder().subject(user.getEmail()).claim("userId", user.getUserId()).claim("role", user.getRole().name())
                .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+expiryMs)).signWith(key()).compact();
    }
    public boolean validateToken(String token){ try{Jwts.parser().verifyWith(key()).build().parseSignedClaims(token); return true;}catch(Exception ex){return false;} }
    public Long extractUserId(String token){return Long.valueOf(parse(token).get("userId").toString());}
    public String extractRole(String token){return String.valueOf(parse(token).get("role"));}
    private Claims parse(String token){return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload();}
}
