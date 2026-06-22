/**
 *
 */
package com.devspace.habbitflow_svc.habit.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devspace.habbitflow_svc.common.dto.ResponseDto;
import com.devspace.habbitflow_svc.habit.dto.request.CategoryDto;
import com.devspace.habbitflow_svc.habit.dto.request.HabitRequestDto;
import com.devspace.habbitflow_svc.habit.dto.response.HabitResponseDto;
import com.devspace.habbitflow_svc.habit.service.HabitService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

/**
 * 
 */
@AllArgsConstructor
@RestController
@RequestMapping(value = "/api/v1/habits")
public class HabitController {

	private final HabitService habitService;

	@GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
	public String getMethodName(@RequestParam String param) {
		return new String();
	}

	@PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<HabitResponseDto> createHabit(@RequestBody final HabitRequestDto req) {
		return habitService.createHabit(req);
	}

	@PostMapping(value = "/categories")
	public ResponseEntity<ResponseDto> createCategory(@Valid @RequestBody final CategoryDto req) {
		return habitService.createCategory(req);
	}

	@GetMapping(value = "/categories")
	public ResponseEntity<List<CategoryDto>> getAllCategories() {
		return habitService.getAllCategories();
	}
}
