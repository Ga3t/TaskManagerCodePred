package com.codepred.taskManager.mapper;

import com.codepred.taskManager.dto.TaskPageResponse;
import com.codepred.taskManager.dto.TaskResponse;
import com.codepred.taskManager.models.TaskEntity;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskMapper {

    public TaskResponse taskEntityToResponse(TaskEntity entity){
        return new TaskResponse(entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getCreatedAt());
    }

    public TaskPageResponse taskEntityPageToPageResponse(Page<TaskEntity> entityPage){

        List<TaskResponse> responses = entityPage
                .map(this::taskEntityToResponse)
                .getContent();

        return new TaskPageResponse(responses,
                entityPage.getSize(),
                entityPage.getNumber(),
                entityPage.isLast(),
                entityPage.getTotalElements());
    }

}
