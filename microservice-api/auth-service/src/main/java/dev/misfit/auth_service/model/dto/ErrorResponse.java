package dev.misfit.auth_service.model.dto;

import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public record ErrorResponse(
        Instant timestamp,
        HttpStatus status,
        String message,
        String path
) {
    public ErrorResponse(HttpStatus status, String message, String path) {
        this(Instant.now(), status, message, path);
    }
}
