package com.taskmanager.task_manager_backend.repository;

import com.taskmanager.task_manager_backend.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
