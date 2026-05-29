package com.sanz.techstore.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        boolean success,
        String message,
        int status,
        String path,
        LocalDateTime timestamp,
        Map<String, String> errors
) {
}