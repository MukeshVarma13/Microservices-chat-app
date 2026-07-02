package dev.misfit.api_gateway.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class BadCredentialsException extends RuntimeException {

    private final HttpStatus status;

    public BadCredentialsException(String message) {
        super(message);
        this.status = HttpStatus.UNAUTHORIZED;
    }

    public BadCredentialsException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
