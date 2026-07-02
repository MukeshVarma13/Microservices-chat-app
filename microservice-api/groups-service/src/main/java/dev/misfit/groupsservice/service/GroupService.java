package dev.misfit.groupsservice.service;

import dev.misfit.groupsservice.model.dto.GroupDto;
import dev.misfit.groupsservice.model.entity.Group;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public interface GroupService {
    GroupDto createGroup(String groupName, MultipartFile profileImage, String creatorId);

    GroupDto getGroup(String groupId);

    GroupDto updateGroup(Group group);

    void deleteGroup(String groupId);

    List<GroupDto> getAllGroups();

    String uploadGroupProfile(MultipartFile file, String groupId);

    boolean removeGroupProfile(String groupId);

    List<GroupDto> getAllGroupsCreatedByUser(String userId);
}
