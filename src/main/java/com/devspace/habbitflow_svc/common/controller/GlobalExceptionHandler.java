/**
 *
 */
package com.devspace.habbitflow_svc.common.controller;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.devspace.habbitflow_svc.common.dto.ErrorResponseDto;
import com.devspace.habbitflow_svc.common.exception.AuthenticationException;
import com.devspace.habbitflow_svc.common.exception.UserNotFoundException;

import io.jsonwebtoken.ExpiredJwtException;

/**
 * 
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	private final static Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponseDto handleIllegalArgumentException(IllegalArgumentException ex) {
		return ErrorResponseDto.builder().code("BAD_REQUEST").message(ex.getMessage()).timestamp(LocalTime.now())
				.build();
	}

	@ExceptionHandler(UserNotFoundException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public ErrorResponseDto handleUserNotFoundException(UserNotFoundException ex) {
		return ErrorResponseDto.builder().code("UNAUTHORIZED_REQUEST").message(ex.getMessage())
				.timestamp(LocalTime.now()).build();
	}

	@ExceptionHandler(AuthenticationException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public ErrorResponseDto handleAuthenticationException(AuthenticationException ex) {
		return ErrorResponseDto.builder().code("UNAUTHORIZED_REQUEST").message(ex.getMessage())
				.timestamp(LocalTime.now()).build();
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, String> handleException(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
		return errors;
	}

	@ExceptionHandler(ExpiredJwtException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public ErrorResponseDto handleExpiredJwtException(ExpiredJwtException ex) {
		return ErrorResponseDto.builder().code("UNAUTHORIZED_REQUEST").message(ex.getMessage())
				.timestamp(LocalTime.now()).build();
	}

}
