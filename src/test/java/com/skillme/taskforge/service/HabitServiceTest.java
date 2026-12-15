package com.skillme.taskforge.service;

import com.skillme.taskforge.model.Habit;
import com.skillme.taskforge.repository.HabitRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HabitServiceTest {

    @Mock
    private HabitRepository habitRepository;

    @InjectMocks
    private HabitService habitService;

    @Test
    void markDoneOnDate_consecutiveDay_incrementsStreak() {
        LocalDate yesterday = LocalDate.of(2026, 12, 14);
        LocalDate today = LocalDate.of(2026, 12, 15);

        Habit habit = new Habit("Practice Java", 2, yesterday);
        habit.setId(1L);

        when(habitRepository.findById(1L)).thenReturn(Optional.of(habit));
        when(habitRepository.save(any(Habit.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Habit updated = habitService.markDoneOnDate(1L, today);

        assertEquals(3, updated.getCurrentStreak());
        assertEquals(today, updated.getLastCompletedDate());
    }

    @Test
    void markDoneOnDate_missedDay_resetsStreakToOne() {
        LocalDate threeDaysAgo = LocalDate.of(2026, 12, 12);
        LocalDate today = LocalDate.of(2026, 12, 15);

        Habit habit = new Habit("Practice Java", 5, threeDaysAgo);
        habit.setId(1L);

        when(habitRepository.findById(1L)).thenReturn(Optional.of(habit));
        when(habitRepository.save(any(Habit.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Habit updated = habitService.markDoneOnDate(1L, today);

        assertEquals(1, updated.getCurrentStreak());
        assertEquals(today, updated.getLastCompletedDate());
    }
}
