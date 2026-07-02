package dev.misfit.simple_chat.service;

import dev.misfit.simple_chat.dto.SignUpRequest;
import dev.misfit.simple_chat.dto.SignUpResponse;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    SignUpResponse createUser(SignUpRequest request);
}
