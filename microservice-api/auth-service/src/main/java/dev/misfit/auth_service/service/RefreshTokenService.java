package dev.misfit.auth_service.service;

import dev.misfit.auth_service.model.dto.TokenResponse;
import dev.misfit.auth_service.model.entity.AuthUser;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

@Service
public interface RefreshTokenService {
    String createRefreshToken(AuthUser user);

    TokenResponse getRefreshToken(String refreshToken, HttpServletResponse response);

    void logout(String refreshToken, HttpServletResponse response);
}
