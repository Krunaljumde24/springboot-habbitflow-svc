/**
 *
 */
package com.devspace.habbitflow_svc.auth.dto;

import com.devspace.habbitflow_svc.user.dto.UserResponseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 
 */
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDto {

	private String accessToken;
	private String refreshToken;
	private String tokenType;
	private Integer expiresIn;
	private UserResponseDto user;

}
