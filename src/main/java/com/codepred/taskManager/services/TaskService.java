package com.codepred.taskManager.services;


import com.codepred.taskManager.dto.TaskPageResponse;
import com.codepred.taskManager.dto.TaskRequest;
import com.codepred.taskManager.dto.TaskResponse;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);
    TaskPageResponse getAllTasks(int pageSize, int pageNo);
    TaskResponse getTaskById(Long id);
    TaskResponse updateTask(Long id, TaskRequest request);
    void deleteTask(Long id);

}
