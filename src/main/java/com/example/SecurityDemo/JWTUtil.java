package com.example.SecurityDemo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
@Component
public class JWTUtil {

    private static final String SECRET =
            "mysecretkeymysecretkeymysecretkey12345";

    private static final long EXPIRATION_TIME = 1000 * 60 * 60;

    private final SecretKey key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

    public String extractUserName(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenExpired(String token) {
        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        String username = extractUserName(token);
        System.out.println("EXPIRATION: " +
                extractAllClaims(token).getExpiration());
        System.out.println("NOW: " + new Date());
        System.out.println("User name in DB"+userDetails.getUsername());
        return username.trim().equals(userDetails.getUsername().trim())
                && !isTokenExpired(token);
    }
//public boolean validateToken(String token, UserDetails userDetails) {
//
//    Claims claims = Jwts.parserBuilder()
//            .setSigningKey(key)
//            .build()
//            .parseClaimsJws(token)
//            .getBody();
//
//    String username = claims.getSubject();
//
//    Date expiration = claims.getExpiration();
//
//    boolean expired = expiration.before(new Date());
//
//    System.out.println("USERNAME TOKEN: " + username);
//    System.out.println("USERNAME DB: " + userDetails.getUsername());
//    System.out.println("EXPIRED: " + expired);
//
//    return username.equals(userDetails.getUsername()) && !expired;
//}
}