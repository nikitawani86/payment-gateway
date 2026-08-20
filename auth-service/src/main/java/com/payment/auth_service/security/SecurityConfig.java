package com.payment.auth_service.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
	
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
		
	    @Bean
		public PasswordEncoder passwordEncode() {
			return new BCryptPasswordEncoder();
		}
	    
	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        http
	            .csrf(csrf -> csrf.disable())

	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/auth/**").permitAll()
	                .anyRequest().authenticated()
	            )

	            .exceptionHandling(exception -> exception
	                .authenticationEntryPoint((request, response, authException) -> {
	                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
	                    response.setContentType("application/json");
	                    response.getWriter().write(
	                        "{\"message\":\"Invalid email or password\"}"
	                    );
	                })
	            )

	            .addFilterBefore(
	                jwtAuthenticationFilter,
	                UsernamePasswordAuthenticationFilter.class
	            );

	        return http.build();
	    }
	    
	    @Bean
	    public AuthenticationManager authenticationManager	(AuthenticationConfiguration configuration) throws Exception {
	    	return configuration.getAuthenticationManager();
	    }
	    
	   
}

