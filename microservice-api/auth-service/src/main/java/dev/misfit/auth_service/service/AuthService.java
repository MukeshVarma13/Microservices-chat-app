package dev.misfit.auth_service.service;

import dev.misfit.auth_service.model.dto.LoginRequest;
import dev.misfit.auth_service.model.dto.RegisterRequest;
import dev.misfit.auth_service.model.dto.TokenResponse;
import dev.misfit.auth_service.model.dto.AuthUserDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AuthService {
    AuthUserDto createUser(RegisterRequest request);

    TokenResponse login(LoginRequest request, HttpServletResponse response);

    AuthUserDto getUser(String id);

    List<AuthUserDto> allUsers();

    AuthUserDto getByEmail(String email);
}
