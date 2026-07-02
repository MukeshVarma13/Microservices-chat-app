package dev.misfit.member_service.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ErrorDecoderException extends RuntimeException {
    private final HttpStatus status;
    public ErrorDecoderException(String message) {
        super(message);
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    }

    public ErrorDecoderException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
