package com.project.task.services;

import com.project.task.domain.entities.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    List<Task> getTasks(UUID taskListId);
    Task createTask(UUID taskListId, Task task);
    Task getTask(UUID taskListId, UUID taskId);
    Task updateTask(UUID taskListId, UUID taskId, Task taskRequest);
    void deleteTask(UUID taskListId, UUID taskId);
}
