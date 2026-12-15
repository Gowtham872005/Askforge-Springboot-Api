package com.skillme.taskforge.service;

import com.skillme.taskforge.exception.TaskNotFoundException;
import com.skillme.taskforge.model.Priority;
import com.skillme.taskforge.model.Task;
import com.skillme.taskforge.repository.TaskRepository;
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
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void completeTask_success_marksTaskCompleted() {
        Task task = new Task("Finish Week 4", "Internship", Priority.HIGH, false, LocalDate.now().plusDays(2));
        task.setId(1L);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task updated = taskService.completeTask(1L);

        assertTrue(updated.isCompleted());
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void completeTask_missingTask_throwsTaskNotFoundException() {
        when(taskRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.completeTask(999L));
        verify(taskRepository, never()).save(any());
    }
}
