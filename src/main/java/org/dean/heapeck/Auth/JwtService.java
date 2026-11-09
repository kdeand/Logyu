package org.dean.heapeck.Auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.dean.heapeck.entities.User;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    // Note: If using Decoders.BASE64, your SECRET_KEY must be a valid Base64 string!
    private static final String SECRET_KEY =
            "c3BlbmRyZWNvcmRyZWFkeXRvb2xsb3R0b2dldGhlcmRvbmVhcm1kZWVwbHljaXJjdXM=";

    private static final long EXPIRATION_TIME = 1000 * 60 * 60;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET_KEY));
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getEmail())
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis() + EXPIRATION_TIME
                        )
                )
                .signWith(getSigningKey())
                .compact();
    }
    //do I put enums of roles??????????????????? eregrhegreurje

    //parse token
    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractEmail(String token) {
        Claims claims = parseToken(token);
        return claims.getSubject();
    }

    //is token expired
    public boolean isTokenExpired(String token) {
        Claims claims = parseToken(token);

        return claims.getExpiration().before(new Date());
    }

    //is token valid
    public boolean isTokenValid(String token, User user) {

        //get token subject
        String email = extractEmail(token);
        //get user email
        return email.equals(user.getEmail()) && !isTokenExpired(token);

    }
}

