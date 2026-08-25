package com.payement.gateway_service.security;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${jwt.secret}")
	private String secret;
	
	public String extractUsername(String token) {
		return Jwts.parser()
				.verifyWith(getSigingKey())
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.getSubject();
		
		
	}
	
	private SecretKey getSigingKey() {
		return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}
	
	public boolean isTokenValid(String token) {
		try {
			Jwts.parser()
			.verifyWith(getSigingKey())
			.build()
			.parseSignedClaims(token);
			
			return true;
		}catch(JwtException | IllegalArgumentException e) {
			return false;
		}
		
	}
	
	
	public String extractRole(String token) {
		return Jwts.parser()
			   .verifyWith(getSigingKey())
			   .build()
			  .parseSignedClaims(token)
			  .getPayload()    // gets the JWT Payload 
			  .get("role",String.class);  //get the role and return it as string
			  
	}
	
}
