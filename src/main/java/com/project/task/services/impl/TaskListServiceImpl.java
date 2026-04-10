package com.project.task.services.impl;

import com.project.task.domain.CreateTaskListRequest;
import com.project.task.domain.dtos.CreateTaskListRequestDto;
import com.project.task.domain.entities.Task;
import com.project.task.domain.entities.TaskList;
import com.project.task.repositories.TaskListRepository;
import com.project.task.services.TaskListService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;

    @Override
    public List<TaskList> getAllTaskLists() {
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(CreateTaskListRequest createTaskListRequest) {
        TaskList newTaskList = new TaskList();
        newTaskList.setTitle(createTaskListRequest.getTitle());
        newTaskList.setDescription(createTaskListRequest.getDescription());

        return taskListRepository.save(newTaskList);
    }

    @Override
    public TaskList getTaskList(UUID taskListId) {
        return taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalStateException("Task list not found"));
    }

    @Transactional
    @Override
    public TaskList updateTaskList(UUID taskListId, CreateTaskListRequest request) {
        TaskList foundTaskList = getTaskList(taskListId);
        foundTaskList.setTitle(request.getTitle());
        foundTaskList.setDescription(request.getDescription());

        return taskListRepository.save(foundTaskList);
    }

    @Transactional
    @Override
    public void deleteTaskList(UUID taskListId) {
        TaskList foundTaskList = getTaskList(taskListId);

        taskListRepository.delete(foundTaskList);
    }
}


