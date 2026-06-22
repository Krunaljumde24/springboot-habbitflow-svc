/**
 *
 */
package com.devspace.habbitflow_svc.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devspace.habbitflow_svc.auth.dto.AuthRequestDto;
import com.devspace.habbitflow_svc.auth.dto.AuthResponseDto;
import com.devspace.habbitflow_svc.auth.dto.RefreshTokenRequestDto;
import com.devspace.habbitflow_svc.auth.dto.RefreshTokenResponseDto;
import com.devspace.habbitflow_svc.auth.service.AuthService;
import com.devspace.habbitflow_svc.user.dto.UserRequestDto;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

/**
 * 
 */
@AllArgsConstructor
@RestController
@RequestMapping(value = "/api/v1/auth")
public class AuthController {

	private final AuthService authService;

	@PostMapping(value = "/register")
	public ResponseEntity<?> register(@Valid @RequestBody final UserRequestDto req) {
		return authService.register(req);
	}

	@PostMapping(value = "/login")
	public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody final AuthRequestDto req) {
		return authService.login(req);
	}

	@PostMapping(value = "/refresh-token")
	public ResponseEntity<RefreshTokenResponseDto> refreshToken(@Valid @RequestBody final RefreshTokenRequestDto req) {
		return authService.refreshToken(req);
	}

}
