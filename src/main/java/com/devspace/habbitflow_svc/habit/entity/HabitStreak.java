/**
 *
 */
package com.devspace.habbitflow_svc.habit.entity;

import java.time.LocalDate;

import com.devspace.habbitflow_svc.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "habit_streak")
public class HabitStreak {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinColumn(name = "habit_id")
	private Habit habit;

	@OneToOne
	@JoinColumn(name = "user_id")
	private User user;

	@Column(name = "last_completed_date")
	private LocalDate lastCompletedDate;

	@Column(name = "updated_at")
	private LocalDate updated_at;

}
