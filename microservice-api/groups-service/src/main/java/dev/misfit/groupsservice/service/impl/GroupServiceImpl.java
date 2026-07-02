package dev.misfit.groupsservice.service.impl;

import dev.misfit.groupsservice.client.S3Client;
import dev.misfit.groupsservice.client.UserClient;
import dev.misfit.groupsservice.exception.BadCredentialsException;
import dev.misfit.groupsservice.exception.ResourceNotFoundException;
import dev.misfit.groupsservice.exception.UploadFailedException;
import dev.misfit.groupsservice.helper.UUIDHelper;
import dev.misfit.groupsservice.model.dto.GroupDto;
import dev.misfit.groupsservice.model.dto.UserDto;
import dev.misfit.groupsservice.model.entity.Group;
import dev.misfit.groupsservice.repository.GroupRepository;
import dev.misfit.groupsservice.service.GroupService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final UserClient userClient;
    private final S3Client s3Client;
    private final ModelMapper mapper;

    public GroupServiceImpl(GroupRepository groupRepository, UserClient userClient, S3Client s3Client, ModelMapper mapper) {
        this.groupRepository = groupRepository;
        this.userClient = userClient;
        this.s3Client = s3Client;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public GroupDto createGroup(String groupName, MultipartFile profileImage, String creatorId) {
        UserDto user = userClient.getUser(creatorId);
        if (user == null) {
            log.error("Creator not found with the given id: {}", creatorId);
            throw new ResourceNotFoundException("Creator not found with the given id: " + creatorId);
        }
        UUID uuid = user.getId();
        String profileUrl = null;
        if (profileImage != null) {
            profileUrl = s3Client.uploadFile(profileImage);
        }
        Group group = Group.builder()
                .createdBy(uuid)
                .name(groupName)
                .profileURL(profileUrl)
                .build();
        Group savedGroup = groupRepository.save(group);
        return mapper.map(savedGroup, GroupDto.class);
    }

    @Override
    public GroupDto getGroup(String groupId) {
        Group group = groupRepository.findById(UUIDHelper.parseUUID(groupId))
                .orElseThrow(() -> new BadCredentialsException("No group found by id: " + groupId));
        return mapper.map(group, GroupDto.class);
    }

    @Override
    @Transactional
    public GroupDto updateGroup(Group group) {
        if (group.getId() == null) {
            throw new ResourceNotFoundException("Ground id cannot be null!");
        }
        groupRepository.findById(group.getId())
                .orElseThrow(() -> new BadCredentialsException("No group found by id: " + group.getId()));
        Group savedGroup = groupRepository.save(group);
        return mapper.map(savedGroup, GroupDto.class);
    }

    @Override
    @Transactional
    public void deleteGroup(String groupId) {
        if (groupId == null) {
            throw new ResourceNotFoundException("Ground id cannot be null!");
        }
        Group group = groupRepository.findById(UUIDHelper.parseUUID(groupId))
                .orElseThrow(() -> new BadCredentialsException("No group found by id: " + groupId));
        if (group.getProfileURL() != null) {
            if (!group.getProfileURL().isEmpty()) {
                String fileNameFromURL = getFileNameFromURL(group.getProfileURL());
                s3Client.deleteFile(fileNameFromURL);
            }
        }
        groupRepository.delete(group);
    }

    @Override
    public List<GroupDto> getAllGroups() {
        return groupRepository.findAll().stream().map(group -> mapper.map(group, GroupDto.class)).toList();
    }

    @Override
    @Transactional
    public String uploadGroupProfile(MultipartFile file, String groupId) {
        Group group = groupRepository.findById(UUIDHelper.parseUUID(groupId))
                .orElseThrow(() -> new BadCredentialsException("No group found by id: " + groupId));
        if (group.getProfileURL() != null) {
            if (!group.getProfileURL().isEmpty()) {
                String fileNameFromURL = getFileNameFromURL(group.getProfileURL());
                s3Client.deleteFile(fileNameFromURL);
            }
        }
        String fileUrl = s3Client.uploadFile(file);
        group.setProfileURL(fileUrl);
        groupRepository.save(group);
        return fileUrl;
    }

    @Override
    public boolean removeGroupProfile(String groupId) {
        Group group = groupRepository.findById(UUIDHelper.parseUUID(groupId))
                .orElseThrow(() -> new BadCredentialsException("No group found by id: " + groupId));
        if (group.getProfileURL() != null) {
            if (!group.getProfileURL().isEmpty()) {
                String fileNameFromURL = getFileNameFromURL(group.getProfileURL());
                boolean deleteStatus = s3Client.deleteFile(fileNameFromURL);
                if (deleteStatus) {
                    group.setProfileURL(null);
                    groupRepository.save(group);
                    return true;
                }
                throw new UploadFailedException("Upload failed!");
            }
        }
        throw new BadCredentialsException("Group doesn't have any profile image!");
    }

    @Override
    public List<GroupDto> getAllGroupsCreatedByUser(String userId) {
        return groupRepository.findAllByCreatedBy(UUIDHelper.parseUUID(userId))
                .stream()
                .map(group -> mapper.map(group, GroupDto.class))
                .toList();
    }

    private String getFileNameFromURL(String url) {
        return url.split("/")[url.split("/").length - 1];
    }
}
