package com.example.merchant_service.merchant_service.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/actuator/**").permitAll().anyRequest().authenticated())
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		
		return http.build();

	}
}


/**
 * @EnableMethodSecuirty : is enables the annotation such as @PreAuthorize
 * CSRF: Cross Site Request Forgery : Mainly concern when authenicatio n uses browser cookies/session
 * JWT Explictly included in the request
 * we are not reolying on a session cookie for authentication for our stateless api  we are normally disable CSRF
 * SessionCreationPolicy.stateless : Don't use http  sessions to maintain authenication Evert request authricates using its own jwt
 * SecurityContextHolder.getContext.setAuthentication(authentication): current request is authenticated as this user
 * 
 * /
 */