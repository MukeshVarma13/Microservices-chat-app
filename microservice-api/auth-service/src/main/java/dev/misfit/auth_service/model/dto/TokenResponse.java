package dev.misfit.auth_service.model.dto;

public record TokenResponse(
        String accessToken,
        String refreshToken,
        long expiresIn,
        String tokenType,
        AuthUserDto user
) {

    public static TokenResponse of(String accessToken, String refreshToken, long expiresIn, AuthUserDto user) {
        return new TokenResponse(accessToken, refreshToken, expiresIn, "Bearer", user);
    }
}
