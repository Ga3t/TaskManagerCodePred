package com.codepred.taskManager.dto;

import java.util.List;

public record TaskPageResponse(
        List<TaskResponse> tasks,
        int pageSize,
        int pageNo,
        boolean isLast,
        long totalElements
) {
}
