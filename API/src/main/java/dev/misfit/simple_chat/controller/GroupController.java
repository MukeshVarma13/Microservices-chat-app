package dev.misfit.simple_chat.controller;

import dev.misfit.simple_chat.dto.CreateGroupRequest;
import dev.misfit.simple_chat.dto.CreateGroupResponse;
import dev.misfit.simple_chat.dto.MessageResponse;
import dev.misfit.simple_chat.service.GroupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/group")
public class GroupController {

    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @GetMapping("/")
    public ResponseEntity<String> health(){
        return ResponseEntity.ok().body("Up and running :)");
    }

    @PostMapping("/create")
    public ResponseEntity<CreateGroupResponse> createGroup(@RequestBody CreateGroupRequest request) {
        return ResponseEntity.ok(groupService.createGroup(request));
    }

    @GetMapping("/{groupId}")
    public ResponseEntity<List<MessageResponse>> getAllTheChatsInTheGroup(@PathVariable long groupId){
        return ResponseEntity.ok(groupService.getChatsOfTheGroup(groupId));
    }

    @PostMapping("/join/{groupId}/{userEmail}")
    public ResponseEntity<Boolean> joinGroup(@PathVariable long groupId, @PathVariable String userEmail){
        return ResponseEntity.ok(groupService.joinGroup(groupId, userEmail));
    }
}
