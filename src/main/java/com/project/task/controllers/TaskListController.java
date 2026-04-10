package com.project.task.controllers;

import com.project.task.domain.CreateTaskListRequest;
import com.project.task.domain.dtos.CreateTaskListRequestDto;
import com.project.task.domain.dtos.TaskDto;
import com.project.task.domain.dtos.TaskListDto;
import com.project.task.domain.entities.Task;
import com.project.task.domain.entities.TaskList;
import com.project.task.mappers.TaskListMapper;
import com.project.task.services.TaskListService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/task-lists")
@RequiredArgsConstructor
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    @GetMapping
    public ResponseEntity<List<TaskListDto>> listTaskLists() {
        List<TaskList> taskLists = taskListService.getAllTaskLists();
        List<TaskListDto> taskListDtos = taskLists.stream()
                .map(taskListMapper::toDto).toList();

        return ResponseEntity.ok(taskListDtos);
    }

    @PostMapping
    public ResponseEntity<TaskListDto> createTaskList(
            @Valid @RequestBody CreateTaskListRequestDto createTaskListRequestDto
    ) {
        CreateTaskListRequest createTaskListRequest = taskListMapper.toCreateTaskListRequest(createTaskListRequestDto);
        TaskList taskList = taskListService.createTaskList(createTaskListRequest);
        TaskListDto taskListDto = taskListMapper.toDto(taskList);

        return new ResponseEntity<>(taskListDto, HttpStatus.CREATED);
    }

    @GetMapping("/{task_list_id}")
    public ResponseEntity<TaskListDto> getTaskList(@PathVariable("task_list_id") UUID taskListId) {
        TaskList foundTaskList = taskListService.getTaskList(taskListId);
        TaskListDto taskListDto = taskListMapper.toDto(foundTaskList);

        return ResponseEntity.ok(taskListDto);
    }

    @PutMapping("/{task_list_id}")
    public ResponseEntity<TaskListDto> updateTaskList(
            @PathVariable("task_list_id") UUID taskListId,
            @Valid @RequestBody CreateTaskListRequestDto createTaskListRequestDto
    ) {
        CreateTaskListRequest createTaskListRequest = taskListMapper.toCreateTaskListRequest(createTaskListRequestDto);
        TaskList updatedTaskList = taskListService.updateTaskList(taskListId, createTaskListRequest);
        TaskListDto updatedTaskListDto = taskListMapper.toDto(updatedTaskList);

        return ResponseEntity.ok(updatedTaskListDto);
    }

    @DeleteMapping("/{task_list_id}")
    public ResponseEntity<Void> deleteTaskList(@PathVariable("task_list_id") UUID taskListId) {
        taskListService.deleteTaskList(taskListId);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
