package dev.misfit.groupsservice.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class UploadFailedException extends RuntimeException {
    private final HttpStatus status;
    public UploadFailedException(String message) {
        super(message);
        this.status = HttpStatus.CONFLICT;
    }
}
