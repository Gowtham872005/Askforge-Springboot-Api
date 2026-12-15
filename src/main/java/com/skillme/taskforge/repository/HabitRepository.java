package com.skillme.taskforge.repository;

import com.skillme.taskforge.model.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitRepository extends JpaRepository<Habit, Long> {
}
