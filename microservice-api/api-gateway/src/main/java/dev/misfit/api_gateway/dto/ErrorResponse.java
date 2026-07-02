package dev.misfit.api_gateway.dto;

import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public record ErrorResponse(
        Instant timestamp,
        HttpStatus status,
        String message
) {
    public ErrorResponse(HttpStatus status, String message) {
        this(Instant.now(), status, message);
    }
}
