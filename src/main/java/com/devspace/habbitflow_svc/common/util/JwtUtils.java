/**
 *
 */
package com.devspace.habbitflow_svc.common.util;

import java.security.Key;
import java.util.Date;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.devspace.habbitflow_svc.auth.dto.AuthResponseDto;
import com.devspace.habbitflow_svc.auth.dto.RefreshTokenResponseDto;
import com.devspace.habbitflow_svc.user.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

/**
 * 
 */
@Configuration
public class JwtUtils {

	private final static Integer ACCESS_TOKEN_EXPIRATION = 1000 * 60 * 10;
	private final static Integer REFRESH_TOKEN_EXPIRATION = 1000 * 60 * 60;

	private final String SECRET = "MyVeryLongSecureSecretKeyOfAtLeast32Bytes!!\"!@#$%^&*((*&^%$#TDRYFYKGJULHJY";

	public AuthResponseDto login(User user) {
		return AuthResponseDto.builder().accessToken(generateToken(user.getEmail(), ACCESS_TOKEN_EXPIRATION))
				.expiresIn(ACCESS_TOKEN_EXPIRATION)
				.refreshToken(generateToken(user.getEmail(), REFRESH_TOKEN_EXPIRATION)).tokenType("Bearer").build();
	}

	private String generateToken(final String email, final Integer expiration) {
		return Jwts.builder().setSubject(email).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(getSigningKey(), SignatureAlgorithm.HS256).compact();
	}

	private Key getSigningKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}

	public RefreshTokenResponseDto getRefreshToken(final String token) {
		Jws<Claims> claims = validateToken(token);
		String accessToken = generateToken(claims.getBody().getSubject(), ACCESS_TOKEN_EXPIRATION);
		String refreshToken = generateToken(claims.getBody().getSubject(), REFRESH_TOKEN_EXPIRATION);
		return RefreshTokenResponseDto.builder().accessToken(accessToken).refreshToken(refreshToken)
				.expiresIn(ACCESS_TOKEN_EXPIRATION).tokenType("Bearer").build();
	}

	private Jws<Claims> validateToken(String token) {
		try {
			Jws<Claims> claims = Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token);
			return claims;
		} catch (Exception ex) {
			throw ex;
		}
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
