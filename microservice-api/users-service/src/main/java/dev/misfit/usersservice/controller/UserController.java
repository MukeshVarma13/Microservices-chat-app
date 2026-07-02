package dev.misfit.usersservice.controller;

import dev.misfit.usersservice.model.dto.CreateUserDto;
import dev.misfit.usersservice.model.dto.UserDto;
import dev.misfit.usersservice.model.entity.User;
import dev.misfit.usersservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/save")
    public ResponseEntity<UserDto> createUser(@RequestBody CreateUserDto user) {
        return new ResponseEntity<>(userService.createUser(user), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable String id) {
        return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
    }

    @GetMapping("/name/{uniqueName}")
    public ResponseEntity<UserDto> getUserByUniqueName(@PathVariable String uniqueName) {
        return new ResponseEntity<>(userService.getUserByUniqueName(uniqueName), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<UserDto> updateUser(@RequestBody User user) {
        return new ResponseEntity<>(userService.updateUser(user), HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PutMapping(value = "/profile/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> updateUserProfileURL(@RequestParam(required = true) MultipartFile file, @PathVariable String id) {
        return new ResponseEntity<>(userService.updateUserProfileURL(file, id), HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/profile/{id}")
    public ResponseEntity<Boolean> removeProfileURL(@PathVariable String id) {
        return new ResponseEntity<>(userService.removeProfile(id), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDto>> getAllUsers(@RequestHeader("userEmail") String email, @RequestHeader("userRoles") String roles) {
        System.out.println("User Email: " + email);
        System.out.println("User Roles: " + roles);
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }
}
