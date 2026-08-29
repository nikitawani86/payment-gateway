package com.payment.auth_service.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.payment.auth_service.domain.Role;
import com.payment.auth_service.dto.AuthResponse;
import com.payment.auth_service.dto.LoginRequest;
import com.payment.auth_service.dto.RegisterRequest;
import com.payment.auth_service.entity.User;
import com.payment.auth_service.exception.EmailAlreadyExistsException;
import com.payment.auth_service.repository.UserRepository;
import com.payment.auth_service.security.JwtService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthServiceImpl  implements AuthService{
	
	private final UserRepository userRepo;
	private final PasswordEncoder passEncoder;
	private final JwtService jwtService;
	private final AuthenticationManager authenticationManager;

	@Override
	public void register(RegisterRequest request) {
		// TODO Auto-generated method stub
		if(userRepo.findByEmail(request.getEmail()).isPresent()) {
			throw new EmailAlreadyExistsException("Email Already Registered");
		}
		
		String encodedPassword = passEncoder.encode(request.getPassword());
		User user  = new User();
		user.setEmail(request.getEmail());
		user.setPassword(encodedPassword);
		user.setRole(Role.MERCHANT);
		userRepo.save(user);
		
	}

	@Override
	public AuthResponse login(LoginRequest request) {
		// TODO Auto-generated method stub
		Authentication  authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
		
		
		String role = authentication.getAuthorities()
					.iterator()
					.next()
					.getAuthority()
					.replace("ROLE_", "");
		
		String token = jwtService.generateToken(request.getEmail(), role);
		return new AuthResponse(token);
	}
	
}
