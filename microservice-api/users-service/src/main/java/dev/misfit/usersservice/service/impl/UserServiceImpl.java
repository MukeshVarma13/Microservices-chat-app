package dev.misfit.usersservice.service.impl;

import dev.misfit.usersservice.client.S3Client;
import dev.misfit.usersservice.exception.BadCredentialsException;
import dev.misfit.usersservice.exception.ResourceNotFoundException;
import dev.misfit.usersservice.helper.UUIDHelper;
import dev.misfit.usersservice.model.dto.CreateUserDto;
import dev.misfit.usersservice.model.dto.UserDto;
import dev.misfit.usersservice.model.entity.User;
import dev.misfit.usersservice.repository.UserRepository;
import dev.misfit.usersservice.service.UserService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper mapper;
    private final S3Client s3Client;

    public UserServiceImpl(UserRepository userRepository, ModelMapper mapper, S3Client s3Client) {
        this.userRepository = userRepository;
        this.mapper = mapper;
        this.s3Client = s3Client;
    }

    @Override
    @Transactional
    public UserDto createUser(CreateUserDto user) {
        if (user.getUniqueName().isEmpty() || user.getId().toString().isEmpty() || user.getFirstName() == null || user.getFirstName().isBlank())  {
            throw new BadCredentialsException("Required fields are missing!");
        }
        if (userRepository.existsByUniqueName(user.getUniqueName())) {
            throw new BadCredentialsException("Name already exists", HttpStatus.BAD_REQUEST);
        }
        User savedUser = userRepository.save(mapper.map(user, User.class));
        return mapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto getUserById(String id) {
        User user = userRepository.findById(UUIDHelper.parseUUID(id))
                .orElseThrow(() -> new ResourceNotFoundException("No user found by id: " + id));
        return mapper.map(user, UserDto.class);
    }

    @Override
    @Transactional
    public UserDto updateUser(User user) {
        User dbUser = userRepository.findByUniqueName(user.getUniqueName())
                .orElseThrow(() -> new ResourceNotFoundException("No user found by email: " + user.getUniqueName()));
        dbUser.setFirstName(dbUser.getFirstName().equals(user.getFirstName()) ? dbUser.getFirstName() : user.getFirstName());
        dbUser.setLastName(dbUser.getLastName().equals(user.getLastName()) ? dbUser.getLastName() : user.getLastName());
        userRepository.save(dbUser);
        return mapper.map(dbUser, UserDto.class);
    }

    @Override
    public void deleteUser(String id) {
        userRepository.findById(UUIDHelper.parseUUID(id))
                .orElseThrow(() -> new ResourceNotFoundException("No user found by id: " + id));
        userRepository.deleteById(UUIDHelper.parseUUID(id));
    }

    @Override
    @Transactional
    public String updateUserProfileURL(MultipartFile file, String id) {
        User user = userRepository.findById(UUIDHelper.parseUUID(id))
                .orElseThrow(() -> new ResourceNotFoundException("No user found by id: " + id));
        if (user.getProfileURL() != null) {
            if (!user.getProfileURL().isEmpty()) {
                String fileName = getFileNameFromURL(user.getProfileURL());
                s3Client.deleteFile(fileName);
            }
        }
        String url = s3Client.uploadFile(file);
        user.setProfileURL(url);
        userRepository.save(user);
        return url;
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> allUsers = userRepository.findAll();
        return allUsers.stream().map(user -> mapper.map(user, UserDto.class)).toList();
    }

    @Override
    public boolean removeProfile(String id) {
        User user = userRepository.findById(UUIDHelper.parseUUID(id))
                .orElseThrow(() -> new ResourceNotFoundException("No user found by id: " + id));
        if (!user.getProfileURL().isEmpty()) {
            String fileName = getFileNameFromURL(user.getProfileURL());
            user.setProfileURL(null);
            userRepository.save(user);
            return s3Client.deleteFile(fileName);
        }
        return true;
    }

    @Override
    public UserDto getUserByUniqueName(String uniqueName) {
        User user = userRepository.findByUniqueName(uniqueName)
                .orElseThrow(() -> new ResourceNotFoundException("No user found by email: " + uniqueName));
        return mapper.map(user, UserDto.class);
    }

    private String getFileNameFromURL(String url) {
        return url.split("/")[url.split("/").length - 1];
    }
}
