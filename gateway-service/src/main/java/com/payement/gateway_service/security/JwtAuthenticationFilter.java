package com.payement.gateway_service.security;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GlobalFilter,Ordered {
	
	private final JwtService jwtService;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		// TODO Auto-generated method stub
		String authHeader = exchange.getRequest()
							.getHeaders()
							.getFirst("Authorization");
		
		if(authHeader == null || !authHeader.startsWith("Bearer ")) {
			return chain.filter(exchange); 
		}
		
		String token = authHeader.substring(7);
		
		if(!jwtService.isTokenValid(token)) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			
			return exchange.getResponse().setComplete();
		}
		
		
		String username = jwtService.extractUsername(token);
		
		return chain.filter(exchange);
	}
	
	public int getOrder() {
		return -1;
	}

}
