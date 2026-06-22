/**
 *
 */
package com.devspace.habbitflow_svc.auth.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.devspace.habbitflow_svc.auth.dto.AuthRequestDto;
import com.devspace.habbitflow_svc.auth.dto.AuthResponseDto;
import com.devspace.habbitflow_svc.auth.dto.RefreshTokenRequestDto;
import com.devspace.habbitflow_svc.auth.dto.RefreshTokenResponseDto;
import com.devspace.habbitflow_svc.common.dto.ErrorResponseDto;
import com.devspace.habbitflow_svc.common.exception.AuthenticationException;
import com.devspace.habbitflow_svc.common.exception.UserNotFoundException;
import com.devspace.habbitflow_svc.common.util.JwtUtils;
import com.devspace.habbitflow_svc.user.dto.UserRequestDto;
import com.devspace.habbitflow_svc.user.dto.UserResponseDto;
import com.devspace.habbitflow_svc.user.entity.User;
import com.devspace.habbitflow_svc.user.repository.UserRepository;

import lombok.AllArgsConstructor;

/**
 * 
 */
@AllArgsConstructor
@Service
public class AuthService {

	private final UserRepository userRepo;
	private final PasswordEncoder encoder;

	private final JwtUtils jwtUtils;

	public ResponseEntity<?> register(final UserRequestDto req) {
		Optional<User> opt = userRepo.findByEmail(req.getEmail());
		if (opt.isPresent()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ErrorResponseDto.builder().code("USER_ALREADY_EXISTS")
							.message("User with email " + req.getEmail() + " already exists.")
							.timestamp(LocalTime.now()).build());
		} else {
			User user = userRepo.save(from(req));
			return ResponseEntity.status(HttpStatus.CREATED).body(from(user));
		}
	}

	private UserResponseDto from(final User user) {
		return UserResponseDto.builder().createdAt(user.getCreated_at()).email(user.getEmail()).id(user.getId())
				.name(user.getFirstName() + " " + user.getLastName()).build();
	}

	private User from(final UserRequestDto req) {
		User user = User.builder().created_at(LocalDate.now()).email(req.getEmail())
				.password_hash(encoder.encode(req.getPassword())).build();
		String[] nm = req.getName().split(" ");
		if (nm.length == 2) {
			user.setFirstName(nm[0]);
			user.setLastName(nm[1]);
			return user;
		} else {
			throw new IllegalArgumentException("Invalid user name.");
		}
	}

	public ResponseEntity<AuthResponseDto> login(final AuthRequestDto req) {
		User user = userRepo.findByEmail(req.getEmail())
				.orElseThrow(() -> new UserNotFoundException("User with email " + req.getEmail() + " not found."));
		if (encoder.matches(req.getPassword(), user.getPassword_hash())) {
			AuthResponseDto resp = jwtUtils.login(user);
			resp.setUser(from(user));
			return ResponseEntity.status(HttpStatus.OK).body(resp);
		} else {
			throw new AuthenticationException("Invalid credentials.");
		}
	}

	public ResponseEntity<RefreshTokenResponseDto> refreshToken(final RefreshTokenRequestDto req) {
		return ResponseEntity.status(HttpStatus.OK).body(jwtUtils.getRefreshToken(req.getRefreshToken()));
	}

}
