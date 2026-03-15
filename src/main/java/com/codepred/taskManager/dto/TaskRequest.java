package com.codepred.taskManager.dto;

import com.codepred.taskManager.models.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record TaskRequest(

        @NotBlank(message = "Title required")
        String title,
        String description,
        @NotNull(message = "Status required")
        Status taskStatus
) {
}
