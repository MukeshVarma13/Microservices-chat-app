package dev.misfit.auth_service.client;

import dev.misfit.auth_service.model.dto.CreateUserDto;
import dev.misfit.auth_service.model.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "USERS-SERVICE")
public interface UserClient {

    @PostMapping("/user/save")
    UserDto createUser(@RequestBody CreateUserDto user);

    @GetMapping("/user/{id}")
    UserDto getUser(@PathVariable String id);
}
