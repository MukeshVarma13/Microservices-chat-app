package dev.misfit.member_service.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import dev.misfit.member_service.exception.ErrorDecoderException;
import dev.misfit.member_service.exception.ResourceNotFoundException;
import dev.misfit.member_service.model.dto.ErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import jakarta.ws.rs.BadRequestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Slf4j
@Configuration
public class CustomErrorDecoder implements ErrorDecoder {

    private final ObjectMapper objectMapper;

    public CustomErrorDecoder(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public Exception decode(String methodKey, Response response) {

        if (response.status() == 503) {
            return new ResourceNotFoundException("Employee service is down. Please try again later.", HttpStatus.SERVICE_UNAVAILABLE);
        }

        try {
            objectMapper.findAndRegisterModules();
            objectMapper.registerModule(new JavaTimeModule());
            objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            String reason = feign.Util.toString(response.body().asReader(StandardCharsets.UTF_8));
            String url = response.request().url();
            log.info(url);
            ErrorResponse errorResponse = objectMapper.readValue(reason, ErrorResponse.class);
            return new ErrorDecoderException(errorResponse.getMessage(), errorResponse.getStatus());
        } catch (IOException e) {
            return new ErrorDecoderException("Failed to parse error response: " + e.getMessage());
        }
    }
}