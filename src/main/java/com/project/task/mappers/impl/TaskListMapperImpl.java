package com.project.task.mappers.impl;

import com.project.task.domain.CreateTaskListRequest;
import com.project.task.domain.dtos.CreateTaskListRequestDto;
import com.project.task.domain.dtos.TaskListDto;
import com.project.task.domain.entities.Task;
import com.project.task.domain.entities.TaskList;
import com.project.task.domain.entities.TaskStatus;
import com.project.task.mappers.TaskListMapper;
import com.project.task.mappers.TaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks())
                        .map(taskDtos -> taskDtos.stream()
                                .map(taskMapper::fromDto)
                                .toList()
                        ).orElse(null),
                null,
                null
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())
                                .map(List::size)
                                .orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::toDto)
                                .toList()
                        ).orElse(null)
        );
    }

    @Override
    public CreateTaskListRequest toCreateTaskListRequest(CreateTaskListRequestDto createTaskListRequestDto) {
        return new CreateTaskListRequest(
                createTaskListRequestDto.getTitle(),
                createTaskListRequestDto.getDescription()
        );
    }

    private double calculateTaskListProgress(List<Task> tasks) {
        if(tasks == null || tasks.isEmpty()) {
            return 0;
        }
        double closedTaskCount = tasks.stream()
                .filter(task -> TaskStatus.CLOSED.equals(task.getStatus()))
                .count();

        return closedTaskCount / tasks.size();
    }


}
