package com.api.rest_api.service.impl;

import com.api.rest_api.constant.LoginResponse;	
import com.api.rest_api.dto.LoginRequest;
import com.api.rest_api.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

	private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

	private final InMemoryUserDetailsManager inMemoryUserDetailsManager;

	private final PasswordEncoder passwordEncoder;

	@Override
	public LoginResponse login(LoginRequest request) {
		log.info("Login request received:{}", request.getUser());
		try {
			UserDetails userDetails = inMemoryUserDetailsManager.loadUserByUsername(request.getUser());
			 LoginResponse response;
			if (passwordEncoder.matches(request.getPassword(), userDetails.getPassword())) {
				 response = LoginResponse.builder().status(LoginResponse.SUCCESS)
						.message("Login Successfully").build();
				log.info("Login response:{}", response);
				return response;
			} else {
				 response = LoginResponse.builder().status(LoginResponse.FAIL).message("Invalid password")
						.build();
				log.info("Login response: {}", response);
				return response;
			}
		} catch (Exception e) {
			LoginResponse response = LoginResponse.builder().status(LoginResponse.FAIL).message("User not found")
					.build();
			log.info("Login response: {}", response);
			return response;
		}

	}
}