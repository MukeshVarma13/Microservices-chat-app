package dev.misfit.chat_service.client;

import dev.misfit.chat_service.model.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USERS-SERVICE")
public interface UserClient {
    @GetMapping("/user/{id}")
    UserDto getUser(@PathVariable String id);

    @GetMapping("/user/name/{uniqueName}")
    UserDto getUserByUniqueName(@PathVariable String uniqueName);
}
