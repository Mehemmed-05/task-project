package com.project.task.services;

import com.project.task.domain.CreateTaskListRequest;
import com.project.task.domain.entities.TaskList;

import java.util.List;
import java.util.UUID;

public interface TaskListService {
    List<TaskList> getAllTaskLists();
    TaskList createTaskList(CreateTaskListRequest createTaskListRequest);
    TaskList getTaskList(UUID taskListId);
    TaskList updateTaskList(UUID taskListId, CreateTaskListRequest request);
    void deleteTaskList(UUID taskListId);
}
