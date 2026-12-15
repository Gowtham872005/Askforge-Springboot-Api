package com.skillme.taskforge.repository;

import com.skillme.taskforge.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCategoryIgnoreCase(String category);
}
