package dev.misfit.auth_service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public class AuthenticationFailedException extends RuntimeException {
    private final HttpStatus status;
    public AuthenticationFailedException(String message) {
        super(message);
        this.status = HttpStatus.UNAUTHORIZED;
    }
}
