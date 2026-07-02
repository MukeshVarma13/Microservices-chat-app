package dev.misfit.member_service.client;


import dev.misfit.member_service.model.dto.GroupDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "GROUPS-SERVICE")
public interface GroupClient {
    @GetMapping("/group/{groupId}")
    GroupDto getGroup(@PathVariable String groupId);
}
