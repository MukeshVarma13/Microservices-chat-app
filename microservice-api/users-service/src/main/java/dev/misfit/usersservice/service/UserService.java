package dev.misfit.usersservice.service;

import dev.misfit.usersservice.model.dto.CreateUserDto;
import dev.misfit.usersservice.model.dto.UserDto;
import dev.misfit.usersservice.model.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public interface UserService {
    UserDto createUser(CreateUserDto user);

    UserDto getUserById(String id);

    UserDto updateUser(User user);

    void deleteUser(String id);

    String updateUserProfileURL(MultipartFile file, String id);

    List<UserDto> getAllUsers();

    boolean removeProfile(String id);

    UserDto getUserByUniqueName(String uniqueName);
}
