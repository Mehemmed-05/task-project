package com.project.task.mappers;

import com.project.task.domain.CreateTaskListRequest;
import com.project.task.domain.dtos.CreateTaskListRequestDto;
import com.project.task.domain.dtos.TaskListDto;
import com.project.task.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);

    CreateTaskListRequest toCreateTaskListRequest(CreateTaskListRequestDto createTaskListRequestDto);
}
