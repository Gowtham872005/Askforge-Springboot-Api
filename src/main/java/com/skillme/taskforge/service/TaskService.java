package com.skillme.taskforge.service;

import com.skillme.taskforge.dto.CreateTaskRequest;
import com.skillme.taskforge.exception.TaskNotFoundException;
import com.skillme.taskforge.model.Task;
import com.skillme.taskforge.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(CreateTaskRequest request) {
        Task task = new Task(
                request.getTitle().trim(),
                request.getCategory(),
                request.getPriority(),
                false,
                request.getDueDate()
        );
        return taskRepository.save(task);
    }

    public List<Task> getTasks(String category) {
        if (category != null && !category.isBlank()) {
            return taskRepository.findByCategoryIgnoreCase(category.trim());
        }
        return taskRepository.findAll();
    }

    public Task completeTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        task.setCompleted(true);
        return taskRepository.save(task);
    }
}
