package dev.misfit.api_gateway.controller;

import dev.misfit.api_gateway.dto.ErrorResponse;
import dev.misfit.api_gateway.exception.ServerDownException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/{service}")
    public ResponseEntity<ErrorResponse> userServiceFallback(@PathVariable(name = "service") String serviceName) {
        ServerDownException ex = new ServerDownException(serviceName.toUpperCase() + " Service is down!");
        return new ResponseEntity<>(new ErrorResponse(ex.getStatus(), ex.getMessage()), HttpStatus.SERVICE_UNAVAILABLE);
    }
}
