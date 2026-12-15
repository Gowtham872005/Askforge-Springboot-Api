package com.skillme.taskforge.service;

import com.skillme.taskforge.dto.CreateHabitRequest;
import com.skillme.taskforge.exception.HabitNotFoundException;
import com.skillme.taskforge.model.Habit;
import com.skillme.taskforge.repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class HabitService {

    private final HabitRepository habitRepository;

    public HabitService(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    public Habit createHabit(CreateHabitRequest request) {
        Habit habit = new Habit(request.getName().trim(), 0, null);
        return habitRepository.save(habit);
    }

    public List<Habit> getAllHabits() {
        return habitRepository.findAll();
    }

    public Habit markDone(Long id) {
        return markDoneOnDate(id, LocalDate.now());
    }

    public Habit markDoneOnDate(Long id, LocalDate completionDate) {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new HabitNotFoundException(id));

        LocalDate lastDate = habit.getLastCompletedDate();
        if (lastDate == null) {
            habit.setCurrentStreak(1);
        } else if (completionDate.equals(lastDate)) {
            // Already marked done today; keep streak unchanged
        } else if (completionDate.equals(lastDate.plusDays(1))) {
            habit.setCurrentStreak(habit.getCurrentStreak() + 1);
        } else {
            // Missed one or more days; reset streak to 1
            habit.setCurrentStreak(1);
        }

        habit.setLastCompletedDate(completionDate);
        return habitRepository.save(habit);
    }

    public Map<String, Object> getHabitStreak(Long id) {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new HabitNotFoundException(id));

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", habit.getId());
        response.put("name", habit.getName());
        response.put("currentStreak", habit.getCurrentStreak());
        response.put("lastCompletedDate", habit.getLastCompletedDate());
        return response;
    }
}
