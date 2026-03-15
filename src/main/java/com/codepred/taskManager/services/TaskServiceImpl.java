package com.codepred.taskManager.services;

import com.codepred.taskManager.dto.TaskPageResponse;
import com.codepred.taskManager.dto.TaskRequest;
import com.codepred.taskManager.dto.TaskResponse;
import com.codepred.taskManager.exceptions.TaskNotFoundException;
import com.codepred.taskManager.mapper.TaskMapper;
import com.codepred.taskManager.models.TaskEntity;
import com.codepred.taskManager.repositories.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TaskServiceImpl implements TaskService{


    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskResponse createTask(TaskRequest request) {

        TaskEntity entity = new TaskEntity();

        entity.setCreatedAt(LocalDateTime.now());
        entity.setTitle(request.title());
        entity.setDescription(request.description());
        entity.setStatus(request.status());

        TaskEntity saved= taskRepository.save(entity);

        return taskMapper.taskEntityToResponse(saved);
    }

    @Override
    public TaskPageResponse getAllTasks(int pageSize, int pageNo) {

        Pageable pageable = PageRequest.of(pageNo, pageSize);

        Page<TaskEntity> pageOfEntities = taskRepository.findAll(pageable);
        return taskMapper.taskEntityPageToPageResponse(pageOfEntities);
    }

    @Override
    public TaskResponse getTaskById(Long id) {

        TaskEntity entity = taskRepository.findById(id)
                .orElseThrow(()-> new TaskNotFoundException("Not found task with id: "+ id));


        return taskMapper.taskEntityToResponse(entity);
    }

    @Override
    public TaskResponse updateTask(Long id, TaskRequest request) {
        TaskEntity entity = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Not found task with id: " + id));

        entity.setTitle(request.title());
        entity.setDescription(request.description());
        entity.setStatus(request.status());

        TaskEntity updated = taskRepository.save(entity);

        return taskMapper.taskEntityToResponse(updated);
    }

    @Override
    public void deleteTask(Long id) {
        if(!taskRepository.existsById(id)){
            throw new TaskNotFoundException("Not found task with id: " + id);
        }
        taskRepository.deleteById(id);
    }
}
