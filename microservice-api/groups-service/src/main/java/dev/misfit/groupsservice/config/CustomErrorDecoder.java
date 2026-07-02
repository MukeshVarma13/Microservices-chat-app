package dev.misfit.groupsservice.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.misfit.groupsservice.exception.ErrorDecoderException;
import dev.misfit.groupsservice.model.dto.ErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.InputStream;

@Configuration
public class CustomErrorDecoder implements ErrorDecoder {

    private final ObjectMapper objectMapper;

    public CustomErrorDecoder(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public Exception decode(String methodKey, Response response) {
        if (response.body() == null) {
            return new ErrorDecoderException("Feign call failed with status: " + response.status());
        }
        try (InputStream inputStream = response.body().asInputStream()) {
            ErrorResponse errorResponse = objectMapper.readValue(inputStream, ErrorResponse.class);
            return new ErrorDecoderException(errorResponse.getMessage(), errorResponse.getStatus());
        } catch (IOException e) {
            return new ErrorDecoderException("Failed to parse error response: " + e.getMessage());
        }
    }
}
