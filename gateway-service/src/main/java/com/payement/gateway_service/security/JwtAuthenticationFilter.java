package com.payement.gateway_service.security;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter implements GlobalFilter,Ordered {
	
	private final JwtService jwtService;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		
		
		// TODO Auto-generated method stub
		String authHeader = exchange.getRequest()
							.getHeaders()
							.getFirst("Authorization");
		
		
		String path = exchange.getRequest()
					.getURI()
					.getPath();
		
		 log.info("JWT Filter called for path: {}", path);
		  log.debug("Authorization header present: {}", authHeader != null);
		
		if(path.startsWith("/auth/")) {
			 log.info("Public authentication endpoint: {}", path);
			return chain.filter(exchange);
		}
		
		if(authHeader == null || !authHeader.startsWith("Bearer ")) {
	
            log.warn("JWT missing for protected endpoint: {}", path);
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}
		
		String token = authHeader.substring(7);
		
		if(!jwtService.isTokenValid(token)) {
			  log.warn("Invalid JWT for endpoint: {}", path);
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			
			return exchange.getResponse().setComplete();
		}
		
		
		String username = jwtService.extractUsername(token);
		String role = jwtService.extractRole(token);
		  log.info("JWT validated successfully for user: {},role {}", username,role);
		
		return chain.filter(exchange);
	}
	
	public int getOrder() {
		return -1;
	}

}
