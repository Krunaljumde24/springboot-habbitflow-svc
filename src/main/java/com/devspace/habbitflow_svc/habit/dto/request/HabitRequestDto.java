/**
 *
 */
package com.devspace.habbitflow_svc.habit.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class HabitRequestDto {

	@NotNull
	private Long userId;

	@NotBlank
	private String title;

	private String description;

	private LocalDate startDate;

	@Min(1)
	private Integer targetCount;

	@NotNull
	private Long categoryId;

	@NotNull
	private ScheduleDto schedule;

}
