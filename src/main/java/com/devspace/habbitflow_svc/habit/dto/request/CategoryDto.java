/**
 *
 */
package com.devspace.habbitflow_svc.habit.dto.request;

import jakarta.validation.constraints.NotBlank;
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
public class CategoryDto {

	@NotBlank
	private String category;
	private String color;
	private String emoji;

}
