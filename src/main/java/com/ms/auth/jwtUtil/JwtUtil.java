package com.ms.auth.jwtUtil;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil 
{
	 private static final String SECRET =
		        "mysecretkeymysecretkeymysecretkey123";

		    private final Key key =
		        Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

	
	
	public String generateToken(String username) 
	{
        return Jwts.builder()
                .setSubject(username)
                .setIssuer("auth-service")
                .setIssuedAt(new Date())
                .setExpiration(
                    new Date(System.currentTimeMillis() + 24 *60 * 60 * 1000)
                )
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
	
	
}