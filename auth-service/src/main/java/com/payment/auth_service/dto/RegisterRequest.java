package com.payment.auth_service.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
	
	@Email
	@NotBlank
	private String email;
	
	@NotBlank
	@Column(unique = true, nullable = false)
	private String password;
	
	

}
