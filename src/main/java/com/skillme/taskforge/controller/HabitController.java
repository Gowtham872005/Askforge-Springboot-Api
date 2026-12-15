package com.skillme.taskforge.controller;

import com.skillme.taskforge.dto.CreateHabitRequest;
import com.skillme.taskforge.model.Habit;
import com.skillme.taskforge.service.HabitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/habits")
public class HabitController {

    private final HabitService habitService;

    public HabitController(HabitService habitService) {
        this.habitService = habitService;
    }

    @PostMapping
    public ResponseEntity<Habit> createHabit(@Valid @RequestBody CreateHabitRequest request) {
        Habit created = habitService.createHabit(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Habit> getHabits() {
        return habitService.getAllHabits();
    }

    @PutMapping("/{id}/mark-done")
    public Habit markDone(@PathVariable Long id) {
        return habitService.markDone(id);
    }

    @GetMapping("/{id}/streak")
    public Map<String, Object> getHabitStreak(@PathVariable Long id) {
        return habitService.getHabitStreak(id);
    }
}
