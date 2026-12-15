package com.skillme.taskforge.exception;

public class TaskNotFoundException extends RuntimeException {
    private final Long id;

    public TaskNotFoundException(Long id) {
        super("Task not found with id: " + id);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
