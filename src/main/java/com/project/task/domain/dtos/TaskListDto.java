package com.project.task.domain.dtos;

import com.project.task.domain.entities.Task;

import java.util.List;
import java.util.UUID;

public record TaskListDto(
        UUID id,
        String title,
        String description,
        Integer count,
        double progress,
        List<TaskDto> tasks
) {
}
