package dev.misfit.api_gateway.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ServerDownException extends RuntimeException {
    private final HttpStatus status;
    public ServerDownException(String message) {
        super(message);
        this.status = HttpStatus.SERVICE_UNAVAILABLE;
    }
}
