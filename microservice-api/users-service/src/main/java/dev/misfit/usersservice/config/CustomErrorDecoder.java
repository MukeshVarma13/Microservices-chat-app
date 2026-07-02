package dev.misfit.usersservice.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.misfit.usersservice.exception.ErrorDecoderException;
import dev.misfit.usersservice.model.dto.ErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.InputStream;

@Configuration
public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
        try {
            InputStream inputStream = response.body().asInputStream();
            ErrorResponse errorResponse = mapper.readValue(inputStream, ErrorResponse.class);
            return new ErrorDecoderException(errorResponse.getMessage(), errorResponse.getStatus());
        } catch (IOException e) {
            throw new ErrorDecoderException(e.getMessage());
        }
    }
}
