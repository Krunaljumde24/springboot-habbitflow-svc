/**
 *
 */
package com.devspace.habbitflow_svc.habit.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.devspace.habbitflow_svc.common.dto.ResponseDto;
import com.devspace.habbitflow_svc.exception.ResourceNotFoundException;
import com.devspace.habbitflow_svc.habit.dto.request.CategoryDto;
import com.devspace.habbitflow_svc.habit.dto.request.HabitRequestDto;
import com.devspace.habbitflow_svc.habit.dto.request.ScheduleDto;
import com.devspace.habbitflow_svc.habit.dto.response.HabitResponseDto;
import com.devspace.habbitflow_svc.habit.entity.Habit;
import com.devspace.habbitflow_svc.habit.entity.HabitCategory;
import com.devspace.habbitflow_svc.habit.repository.HabitCategoryRepository;
import com.devspace.habbitflow_svc.habit.repository.HabitRepository;
import com.devspace.habbitflow_svc.user.entity.User;
import com.devspace.habbitflow_svc.user.repository.UserRepository;

import lombok.AllArgsConstructor;

/**
 * 
 */
@AllArgsConstructor
@Service
public class HabitService {

	private final UserRepository userRepo;
	private final HabitRepository habitRepo;
	private final HabitCategoryRepository categoryRepo;

	public ResponseEntity<HabitResponseDto> createHabit(HabitRequestDto req) {
		User user = userRepo.findById(req.getUserId())
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		HabitCategory category = categoryRepo.findById(req.getCategoryId())
				.orElseThrow(() -> new ResourceNotFoundException("Category not found"));
		Habit habit = mapToEntity(req, user, category);
		Habit savedHabit = habitRepo.save(habit);
		return ResponseEntity.status(HttpStatus.CREATED).body(from(savedHabit));
	}

	private Habit mapToEntity(final HabitRequestDto req, final User user, final HabitCategory category) {

		return Habit.builder().user(user).category(category).title(req.getTitle()).description(req.getDescription())
				.targetCount(req.getTargetCount()).frequency(req.getSchedule().getFrequency())
				.startDate(req.getStartDate() != null ? req.getStartDate() : LocalDate.now()).build();
	}

	private HabitResponseDto from(final Habit h) {
		return HabitResponseDto.builder().category(h.getCategory().getLabel()).cratedAt(h.getStartDate())
				.description(h.getDescription()).id(h.getId())
				.schedule(ScheduleDto.builder().frequency(h.getFrequency()).build()).startDate(h.getStartDate())
				.build();
	}

	public ResponseEntity<ResponseDto> createCategory(final CategoryDto req) {
		HabitCategory category = HabitCategory.builder().label(req.getCategory()).color(req.getColor())
				.emoji(req.getEmoji()).build();
		categoryRepo.save(category);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ResponseDto.builder().message("Category " + req.getCategory() + "  created.").build());
	}

	public ResponseEntity<List<CategoryDto>> getAllCategories() {
		return ResponseEntity.ok(from(categoryRepo.findAll()));
	}

	private List<CategoryDto> from(List<HabitCategory> hbs) {
		return hbs.stream()
				.map(h -> CategoryDto.builder().category(h.getLabel()).color(h.getColor()).emoji(h.getEmoji()).build())
				.toList();
	}
}
