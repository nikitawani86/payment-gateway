package com.example.merchant_service.merchant_service.security;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	
	private final JwtService jwtService;
	
	private static final Logger Log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		log.info("JWT FILTER CALLED for path: {}", request.getRequestURI());
		String authHeader = request.getHeader("Authorization");
		log.info("Authorization header present: {}", authHeader != null);
		log.info("Authorization header: {}", authHeader);
		//No Jwt
//		if(authHeader == null || authHeader.startsWith("Bearer ")) {
//			
//			 log.warn("JWT missing or invalid Authorization header");
//			filterChain.doFilter(request, response);
//			return;
//		}
		
		if (authHeader == null) {
		    log.warn("Authorization header is null");
		    filterChain.doFilter(request, response);
		    return;
		}

		if (!authHeader.startsWith("Bearer ")) {
		    log.warn("Authorization header does not start with Bearer");
		    filterChain.doFilter(request, response);
		    return;
		}

		log.info("Bearer token detected");
		
		//Extract JWT
		String token = authHeader.substring(7);
		log.info("JWT received");
		
		//Validate JWT
		if(!jwtService.isTokenValid(token)) {
			 log.warn("JWT validation failed");
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			return;
		}
		
		//Extract Uername
		String username = jwtService.extractUserName(token);
		
		String role = jwtService.extractRole(token);
		
		log.info("Authenticated user: {}", username);
		log.info("JWT role: {}", role);
		log.info("Granted authority: ROLE_{}", role);
		
		//Create Authority
		SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role);
		
		//Create Authentication
		UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username,null, java.util.List.of(authority));
		
		//Store authentication
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		log.info(
			    "Authentication set successfully. User: {}, Authority: {}",
			    username,
			    authority.getAuthority());
				
		//continue request
		filterChain.doFilter(request, response);
				
		
	}

	
}
