package com.task.project.dtos;

import java.time.LocalDateTime;

public record ErrorResponseDTO (
        String message,
        LocalDateTime errorTime,
        String detailedMessage
) {
}
