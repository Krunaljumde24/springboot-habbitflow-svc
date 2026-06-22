/**
 *
 */
package com.devspace.habbitflow_svc.habit.dto.request;

import com.devspace.habbitflow_svc.common.constants.Frequency;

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
public class ScheduleDto {

	private Frequency frequency;

}
