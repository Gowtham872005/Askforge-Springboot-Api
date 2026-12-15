package com.skillme.taskforge.exception;

public class HabitNotFoundException extends RuntimeException {
    private final Long id;

    public HabitNotFoundException(Long id) {
        super("Habit not found with id: " + id);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
