/**
 *
 */
package com.devspace.habbitflow_svc.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 
 */
@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RefreshTokenResponseDto {

	private String accessToken;
	private String refreshToken;
	private String tokenType;
	private Integer expiresIn;

}
