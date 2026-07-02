package dev.misfit.usersservice.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDecoderException extends RuntimeException {

    private HttpStatus status;

    public ErrorDecoderException(String message) {
        super(message);
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    }

    public ErrorDecoderException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
