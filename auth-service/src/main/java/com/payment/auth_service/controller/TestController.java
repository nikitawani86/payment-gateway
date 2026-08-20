package com.payment.auth_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
	
	@GetMapping("/merchant")
	@PreAuthorize("hasRole('MERCHANT')")
	public ResponseEntity<String> merchantTest(){
		return ResponseEntity.ok("Merchant access succssful");
		
	}
	
	@GetMapping("/admin")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> adminTest(){
		return ResponseEntity.ok("Admin access successful");
	}
}
