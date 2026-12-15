package com.skillme.taskforge.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateHabitRequest {

    @NotBlank(message = "Habit name must not be blank")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
