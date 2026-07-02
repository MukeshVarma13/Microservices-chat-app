package dev.misfit.member_service.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class ErrorResponse {
    private Instant timestamp;
    private HttpStatus status;
    private String message;
    private String path;

    public ErrorResponse(HttpStatus status, String message, String path) {
        this.status = status;
        this.message = message;
        this.path = path;
        this.timestamp = Instant.now();
    }
}
