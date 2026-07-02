package dev.misfit.simple_chat.service.impl;

import dev.misfit.simple_chat.dto.SignUpRequest;
import dev.misfit.simple_chat.dto.SignUpResponse;
import dev.misfit.simple_chat.entity.User;
import dev.misfit.simple_chat.repository.UserRepository;
import dev.misfit.simple_chat.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public SignUpResponse createUser(SignUpRequest request) {
        User saveUser = userRepository.save(
                User.builder()
                        .userName(request.getUserName())
                        .userEmail(request.getUserEmail())
                        .userPassword(request.getUserPassword())
                        .userProfile(null)
                        .build()
        );
        return SignUpResponse.builder()
                .userId(saveUser.getUserId())
                .userName(saveUser.getUserName())
                .userEmail(saveUser.getUserEmail())
                .build();
    }
}
