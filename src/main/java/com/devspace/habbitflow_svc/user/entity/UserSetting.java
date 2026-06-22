/**
 *
 */
package com.devspace.habbitflow_svc.user.entity;

import java.time.LocalDate;
import java.util.TimeZone;

import com.devspace.habbitflow_svc.common.constants.UserStreakRule;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "user_settings")
public class UserSetting {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private TimeZone timeZone;
	private Boolean notificationEnabled;

	@Enumerated(EnumType.STRING)
	private UserStreakRule streakRule;

	private LocalDate created_at;
	private LocalDate updated_at;
}
