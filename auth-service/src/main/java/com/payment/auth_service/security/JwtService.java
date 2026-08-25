package com.payment.auth_service.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;



@Service
public class JwtService {

	@Value("${jwt.secret}")
	private String secret;
	
	
    @Value("${jwt.expiration}")
	private long expiration;
	
    //Generate Toekn
	public String generateToken(String email, String role) {
		
		Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		
		return Jwts.builder()
				.subject(email)
				.claim("role", role)
				.issuedAt(new java.util.Date())
				.expiration(new java.util.Date(System.currentTimeMillis() + expiration))
				.signWith(key)
				.compact();
	}
		//Extract Username
		public String extractUserName(String token) {
			return Jwts.parser()
			.verifyWith(getSigningKey())
			.build()
			.parseSignedClaims(token)
			.getPayload()
			.getSubject();
			
		}
		
		
		
		private SecretKey getSigningKey() {
			return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		}
		
		
	
}
