package dev.misfit.auth_service.controller;

import dev.misfit.auth_service.model.dto.LoginRequest;
import dev.misfit.auth_service.model.dto.RegisterRequest;
import dev.misfit.auth_service.model.dto.TokenResponse;
import dev.misfit.auth_service.model.dto.AuthUserDto;
import dev.misfit.auth_service.service.AuthService;
import dev.misfit.auth_service.service.RefreshTokenService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;

    public AuthController(AuthService authService, RefreshTokenService refreshTokenService) {
        this.authService = authService;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthUserDto> createdUser(@RequestBody RegisterRequest request) {
        return new ResponseEntity<>(authService.createUser(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> loginUser(@RequestBody LoginRequest request, HttpServletResponse response) {
        return new ResponseEntity<>(authService.login(request, response), HttpStatus.OK);
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refreshToken(@CookieValue(name = "refreshToken", required = true) String refreshToken, HttpServletResponse response) {
        return new ResponseEntity<>(refreshTokenService.getRefreshToken(refreshToken, response), HttpStatus.OK);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@CookieValue(name = "refreshToken", required = false) String refreshToken, HttpServletResponse response) {
        if (refreshToken == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        refreshTokenService.logout(refreshToken, response);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthUserDto> getUser(@PathVariable String id) {
        return new ResponseEntity<>(authService.getUser(id), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<AuthUserDto>> getAllUsers() {
        return ResponseEntity.ok(authService.allUsers());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<AuthUserDto> getByEmail(@PathVariable String email) {
        return new ResponseEntity<>(authService.getByEmail(email), HttpStatus.OK);
    }
}
