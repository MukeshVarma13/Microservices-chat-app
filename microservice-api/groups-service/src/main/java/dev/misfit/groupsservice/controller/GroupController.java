package dev.misfit.groupsservice.controller;

import dev.misfit.groupsservice.model.dto.GroupDto;
import dev.misfit.groupsservice.model.entity.Group;
import dev.misfit.groupsservice.service.GroupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/group")
public class GroupController {

    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping("/create/{creator}/{name}")
    public ResponseEntity<GroupDto> createGroup(
            @PathVariable(name = "creator") String creatorId,
            @RequestParam(name = "file", required = false) MultipartFile profileImage,
            @PathVariable(name = "name") String groupName
    ) {
        return new ResponseEntity<>(groupService.createGroup(groupName, profileImage, creatorId), HttpStatus.CREATED);
    }

    @GetMapping("/{groupId}")
    public ResponseEntity<GroupDto> getGroup(@PathVariable String groupId) {
        return new ResponseEntity<>(groupService.getGroup(groupId), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<GroupDto> updateGroup(@RequestBody Group group) {
        return new ResponseEntity<>(groupService.updateGroup(group), HttpStatus.OK);
    }

    @DeleteMapping("/{groupId}")
    public ResponseEntity<Void> deleteGroup(@PathVariable String groupId) {
        groupService.deleteGroup(groupId);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<GroupDto>> getAllGroups() {
        return new ResponseEntity<>(groupService.getAllGroups(), HttpStatus.OK);
    }

    @PutMapping("/upload/{groupId}")
    public ResponseEntity<String> uploadGroupProfile(@RequestParam("file") MultipartFile file, @PathVariable String groupId) {
        return new ResponseEntity<>(groupService.uploadGroupProfile(file, groupId), HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/profile/{groupId}")
    public ResponseEntity<Boolean> removeGroupProfile(@PathVariable String groupId) {
        return new ResponseEntity<>(groupService.removeGroupProfile(groupId), HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<GroupDto>> getAllGroupsCreatedByUser(@PathVariable String userId) {
        return new ResponseEntity<>(groupService.getAllGroupsCreatedByUser(userId), HttpStatus.OK);
    }
}
