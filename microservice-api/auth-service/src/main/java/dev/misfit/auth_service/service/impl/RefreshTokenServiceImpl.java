package dev.misfit.auth_service.service.impl;

import dev.misfit.auth_service.exception.BadCredentialsException;
import dev.misfit.auth_service.model.dto.TokenResponse;
import dev.misfit.auth_service.model.dto.AuthUserDto;
import dev.misfit.auth_service.model.entity.RefreshToken;
import dev.misfit.auth_service.model.entity.AuthUser;
import dev.misfit.auth_service.repository.RefreshTokenRepository;
import dev.misfit.auth_service.repository.UserRepository;
import dev.misfit.auth_service.service.RefreshTokenService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    @Value("${security.jwt.refresh-ttl-seconds}")
    private Long refreshTtlSeconds;

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final CookieService cookieService;
    private final ModelMapper mapper;

    public RefreshTokenServiceImpl(
            UserRepository userRepository,
            RefreshTokenRepository refreshTokenRepository,
            JwtService jwtService, CookieService cookieService,
            ModelMapper mapper
    ) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
        this.cookieService = cookieService;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public String createRefreshToken(AuthUser user) {
        RefreshToken token = refreshTokenRepository.findByUserId(user.getId()).orElseGet(() -> {
            RefreshToken newToken = new RefreshToken();
            newToken.setUser(user);
            return newToken;
        });
        String jti = UUID.randomUUID().toString();
        String refreshToken = jwtService.generateRefreshToken(user, jti);
        token.setCreatedAt(Instant.now());
        token.setRevoked(false);
        token.setToken(jti);
        token.setExpiresAt(Instant.now().plusSeconds(refreshTtlSeconds));
        refreshTokenRepository.save(token);
        return refreshToken;
    }


    @Override
    public TokenResponse getRefreshToken(String refreshToken, HttpServletResponse response) {
        if (!jwtService.isRefreshToken(refreshToken)) {
            throw new BadCredentialsException("Invalid Refresh Token Type");
        }

        String jti = jwtService.getJti(refreshToken);
        RefreshToken tokenByJti = refreshTokenRepository.findByToken(jti)
                .orElseThrow(() -> new BadCredentialsException("Refresh Token not recognized"));

        UUID userId = jwtService.getUserId(refreshToken);
        AuthUser user = userRepository.findById(userId)
                .orElseThrow(() -> new BadCredentialsException("Invalid User id: " + userId));

        RefreshToken storedToken = refreshTokenRepository.findByUserId(userId)
                .orElseThrow(() -> new BadCredentialsException("Refresh Token not recognized"));

        if (storedToken.isRevoked()) {
            throw new BadCredentialsException("Refresh token is revoked");
        }

        if (storedToken.getExpiresAt().isBefore(Instant.now())) {
            throw new BadCredentialsException("Refresh token expired");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String newSavedRefreshToken = createRefreshToken(user);
        cookieService.attachCookie(newSavedRefreshToken, response);
        return TokenResponse.of(accessToken, newSavedRefreshToken, jwtService.getAccessTtlSeconds(), mapper.map(user, AuthUserDto.class));
    }

    @Override
    public void logout(String refreshToken, HttpServletResponse response) {
        try {
            if (jwtService.isRefreshToken(refreshToken)) {
                String jti = jwtService.getJti(refreshToken);
                refreshTokenRepository.findByToken(jti).ifPresent(rt -> {
                    rt.setRevoked(true);
                    refreshTokenRepository.save(rt);
                });
            }
        } catch (JwtException ignored) {
        }
        cookieService.clearRefreshToken(response);
    }
}
