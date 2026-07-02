package dev.misfit.auth_service.service.impl;

import dev.misfit.auth_service.client.UserClient;
import dev.misfit.auth_service.exception.AuthenticationFailedException;
import dev.misfit.auth_service.exception.BadCredentialsException;
import dev.misfit.auth_service.exception.ResourceNotFoundException;
import dev.misfit.auth_service.helper.UUIDHelper;
import dev.misfit.auth_service.model.dto.*;
import dev.misfit.auth_service.model.entity.AuthUser;
import dev.misfit.auth_service.model.enums.Provider;
import dev.misfit.auth_service.model.enums.Roles;
import dev.misfit.auth_service.repository.UserRepository;
import dev.misfit.auth_service.service.AuthService;
import dev.misfit.auth_service.service.RefreshTokenService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final CookieService cookieService;
    private final UserClient userClient;

    public AuthServiceImpl(
            UserRepository userRepository,
            ModelMapper mapper,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            RefreshTokenService refreshTokenService, CookieService cookieService, UserClient userClient
    ) {
        this.userRepository = userRepository;
        this.mapper = mapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.cookieService = cookieService;
        this.userClient = userClient;
    }

    @Override
    @Transactional
    public AuthUserDto createUser(RegisterRequest request) {

        if (request.getEmail() == null || request.getEmail().isEmpty()) throw new BadCredentialsException("Email is required");
        if (userRepository.existsByEmail(request.getEmail())) throw new BadCredentialsException("Email already exists");

        request.setPassword(passwordEncoder.encode(request.getPassword()));
        AuthUser user = AuthUser.builder()
                .uniqueName("@" + userNameFromEmail(request.getEmail()))
                .email(request.getEmail())
                .password(request.getPassword())
                .roles(new Roles[]{Roles.USER})
                .isEnable(true)
                .isLocked(true)
                .failedLoginAttempts(0)
                .provider(Provider.LOCAL)
                .build();

        AuthUser savedUser = userRepository.save(user);
        CreateUserDto build = CreateUserDto.builder()
                .id(savedUser.getId())
                .uniqueName(savedUser.getUniqueName())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .build();
        UserDto userClientUser = userClient.createUser(build);
        AuthUserDto map = mapper.map(savedUser, AuthUserDto.class);
        map.setFirstName(userClientUser.getFirstName());
        map.setLastName(userClientUser.getLastName());
        map.setProfileURL(userClientUser.getProfileURL());
        return map;
    }

    @Override
    @Transactional
    public TokenResponse login(LoginRequest request, HttpServletResponse response) {
        AuthUser user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found by email: " + request.getEmail()));

        if (!user.getProvider().equals(Provider.LOCAL)) {
            throw new BadCredentialsException("Login failed! Email logged using " + user.getProvider());
        }

        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        } catch (AuthenticationException e) {
            throw new AuthenticationFailedException(e.getMessage());
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = refreshTokenService.createRefreshToken(user);
        cookieService.attachCookie(refreshToken, response);
        UserDto userClientUser = userClient.getUser(UUIDHelper.parse(user.getId()));
        AuthUserDto map = mapper.map(user, AuthUserDto.class);
        map.setFirstName(userClientUser.getFirstName());
        map.setLastName(userClientUser.getLastName());
        map.setProfileURL(userClientUser.getProfileURL());
        return TokenResponse.of(accessToken, refreshToken, jwtService.getAccessTtlSeconds(), map);
    }

    @Override
    public AuthUserDto getUser(String id) {
        AuthUser user = userRepository.findById(UUIDHelper.parse(id))
                .orElseThrow(() -> new ResourceNotFoundException("User not found by id: " + id));
        return mapper.map(user, AuthUserDto.class);
    }

    @Override
    public List<AuthUserDto> allUsers() {
        List<AuthUser> users = userRepository.findAll();
        return users.stream().map(user -> mapper.map(user, AuthUserDto.class)).toList();
    }

    @Override
    public AuthUserDto getByEmail(String email) {
        AuthUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found by email: " + email));
        return mapper.map(user, AuthUserDto.class);
    }

    private String userNameFromEmail(String email) {
        return email.split("@")[0];
    }
}
