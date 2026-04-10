package com.project.task.controllers;

import com.project.task.domain.dtos.TaskDto;
import com.project.task.domain.entities.Task;
import com.project.task.mappers.TaskMapper;
import com.project.task.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/task-lists/{task_list_id}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @GetMapping
    public ResponseEntity<List<TaskDto>> listTasks(@PathVariable("task_list_id") UUID taskListId) {
        List<Task> tasks = taskService.getTasks(taskListId);
        List<TaskDto> taskDtos = tasks.stream().map(taskMapper::toDto).toList();

        return ResponseEntity.ok(taskDtos);
    }

    @PostMapping
    public ResponseEntity<TaskDto> createTask(
            @PathVariable("task_list_id") UUID taskListId,
            @RequestBody TaskDto taskDtoRequest
    ) {
        Task taskRequest = taskMapper.fromDto(taskDtoRequest);
        Task createdTask = taskService.createTask(taskListId, taskRequest);
        TaskDto createdTaskDto = taskMapper.toDto(createdTask);

        return new ResponseEntity<>(createdTaskDto, HttpStatus.CREATED);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskDto> getTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable UUID taskId
    ) {
        Task foundTask = taskService.getTask(taskListId, taskId);
        TaskDto foundTaskDto = taskMapper.toDto(foundTask);

        return ResponseEntity.ok(foundTaskDto);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskDto> updateTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable UUID taskId,
            @RequestBody TaskDto taskDtoRequest
    ) {
        Task taskRequest = taskMapper.fromDto(taskDtoRequest);
        Task updatedTask = taskService.updateTask(taskListId, taskId, taskRequest);
        TaskDto updatedTaskDto = taskMapper.toDto(updatedTask);

        return ResponseEntity.ok(updatedTaskDto);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable("task_list_id") UUID taskListId,
            @PathVariable UUID taskId
    ) {
        taskService.deleteTask(taskListId, taskId);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
