/**
 *
 */
package com.devspace.habbitflow_svc.habit.dto.response;

import java.time.LocalDate;

import com.devspace.habbitflow_svc.habit.dto.request.ScheduleDto;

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
public class HabitResponseDto {

	private Long id;
	private String title;
	private String description;
	private String category;
	private LocalDate startDate;
	private ScheduleDto schedule;
	private LocalDate cratedAt;

}
