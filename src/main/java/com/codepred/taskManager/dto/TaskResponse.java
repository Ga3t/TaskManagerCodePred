package com.codepred.taskManager.dto;

import com.codepred.taskManager.models.Status;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        Status taskStatus,
        LocalDateTime createdAt
) {
}
