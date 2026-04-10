package com.project.task.services.impl;

import com.project.task.domain.entities.Task;
import com.project.task.domain.entities.TaskList;
import com.project.task.domain.entities.TaskPriority;
import com.project.task.domain.entities.TaskStatus;
import com.project.task.repositories.TaskListRepository;
import com.project.task.repositories.TaskRepository;
import com.project.task.services.TaskListService;
import com.project.task.services.TaskService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    @Override
    public List<Task> getTasks(UUID taskListId) {
        return taskRepository.findAllByTaskListId(taskListId);
    }

    @Transactional
    @Override
    public Task createTask(UUID taskListId, Task taskRequest) {
        if(taskRequest.getId() != null) {
            throw new IllegalArgumentException("Task already has an ID!");
        }
        if(taskRequest.getTitle() == null || taskRequest.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task must have a title!");
        }

        TaskList foundTaskList = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Task List ID provided"));

        TaskPriority priority = Optional.ofNullable(taskRequest.getPriority())
                .orElse(TaskPriority.MEDIUM);

        Task newTask = Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .dueDate(taskRequest.getDueDate())
                .priority(priority)
                .status(TaskStatus.OPEN)
                .taskList(foundTaskList)
                .build();

        return taskRepository.save(newTask);
    }

    @Override
    public Task getTask(UUID taskListId, UUID taskId) {
        return taskRepository.findByTaskListIdAndId(taskListId, taskId)
                .orElseThrow(() -> new IllegalStateException("Task not found"));
    }

    @Transactional
    @Override
    public Task updateTask(UUID taskListId, UUID taskId, Task taskRequest) {
        if(taskRequest.getId() == null) {
            throw new IllegalArgumentException("Task must have an ID!");
        }
        if(!Objects.equals(taskId, taskRequest.getId())) {
            throw new IllegalArgumentException("Task IDs don't match");
        }

        Task existingTask = getTask(taskListId, taskId);

        existingTask.setTitle(taskRequest.getTitle());
        existingTask.setDescription(taskRequest.getDescription());
        existingTask.setDueDate(taskRequest.getDueDate());
        existingTask.setPriority(taskRequest.getPriority());
        existingTask.setStatus(taskRequest.getStatus());

        return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void deleteTask(UUID taskListId, UUID taskId) {
        Task foundTask = getTask(taskListId, taskId);

        taskRepository.delete(foundTask);
    }


}
