package dev.misfit.groupsservice.client;

import dev.misfit.groupsservice.model.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USERS-SERVICE")
public interface UserClient {
    @GetMapping("/user/{id}")
    UserDto getUser(@PathVariable String id);
}
