/**
 *
 */
package com.devspace.habbitflow_svc.habit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devspace.habbitflow_svc.habit.entity.HabitCategory;

/**
 * 
 */
@Repository
public interface HabitCategoryRepository extends JpaRepository<HabitCategory, Long> {

}
