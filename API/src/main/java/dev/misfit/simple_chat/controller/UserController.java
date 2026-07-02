package dev.misfit.simple_chat.controller;

import dev.misfit.simple_chat.dto.SignUpRequest;
import dev.misfit.simple_chat.dto.SignUpResponse;
import dev.misfit.simple_chat.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponse> createUser(@RequestBody SignUpRequest request) {
        return ResponseEntity.ok(service.createUser(request));
    }

}
