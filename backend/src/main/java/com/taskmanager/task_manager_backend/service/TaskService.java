package com.taskmanager.task_manager_backend.service;

import com.taskmanager.task_manager_backend.dto.TaskRequest;
import com.taskmanager.task_manager_backend.dto.TaskResponse;
import com.taskmanager.task_manager_backend.entity.Task;
import com.taskmanager.task_manager_backend.exception.TaskNotFoundException;
import com.taskmanager.task_manager_backend.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    // с получением списка, получением по id, созданием, обновлением и удалением.
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Add task
    public TaskResponse createTask (TaskRequest request) {

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task savedTask = taskRepository.save(task);
        return toTaskResponse(savedTask);
    }

    // Get task by id
    public TaskResponse getTaskById (Long id) {
        Task task = findTaskById(id);

        return toTaskResponse(task);
    }

    // Get all tasks
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll().stream().map(this::toTaskResponse).toList();
    }

    // Update task by id
    public TaskResponse updateTask (Long id,TaskRequest request) {
        Task task = findTaskById(id);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task savedTask = taskRepository.save(task);
        return toTaskResponse(savedTask);
    }

    // Delete task by id
    public void deleteTask (Long id) {
        Task task = findTaskById(id);

        taskRepository.delete(task);
    }

    private Task findTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    private TaskResponse toTaskResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setPriority(task.getPriority());
        response.setDueDate(task.getDueDate());
        return response;
    }
}
