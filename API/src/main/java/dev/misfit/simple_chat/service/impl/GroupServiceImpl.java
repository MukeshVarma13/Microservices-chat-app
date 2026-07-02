package dev.misfit.simple_chat.service.impl;

import dev.misfit.simple_chat.dto.CreateGroupRequest;
import dev.misfit.simple_chat.dto.CreateGroupResponse;
import dev.misfit.simple_chat.dto.MessageResponse;
import dev.misfit.simple_chat.entity.ChatMessage;
import dev.misfit.simple_chat.entity.Group;
import dev.misfit.simple_chat.entity.User;
import dev.misfit.simple_chat.repository.GroupRepository;
import dev.misfit.simple_chat.repository.UserRepository;
import dev.misfit.simple_chat.service.GroupService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository repository;
    private final UserRepository userRepository;

    public GroupServiceImpl(GroupRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @Override
    public CreateGroupResponse createGroup(CreateGroupRequest request) {

        User creater = userRepository.findById(request.getUserId()).orElseThrow(() ->
                new RuntimeException("User not found")
        );

        Group saveGroup = repository.save(
                Group.builder()
                .groupName(request.getGroupName())
                .groupDescription(request.getGroupDescription())
                .users(Collections.singletonList(creater))
                .groupProfile(null)
                .build()
        );
        return CreateGroupResponse.builder()
                .groupId(saveGroup.getGroupId())
                .groupName(saveGroup.getGroupName())
                .groupDescription(saveGroup.getGroupDescription())
                .build();
    }

    @Override
    public List<MessageResponse> getChatsOfTheGroup(long groupId) {
        Group groupChats = repository.findById(groupId).orElseThrow(() -> new RuntimeException("No group found"));
        List<ChatMessage> messages = groupChats.getMessages();

        if (messages == null){
            return new ArrayList<>();
        }

        return messages.stream().map(
                message -> MessageResponse.builder()
                        .message(message.getContent())
                        .type(message.getMessageType())
                        .senderName(message.getSender().getUserName())
                        .senderProfile(message.getSender().getUserProfile())
                        .time(message.getTimeStamp())
                        .build()).toList();
    }

    @Override
    @Transactional
    public Boolean joinGroup(long groupId, String userEmail) {
        Group groupChats = repository.findById(groupId).orElseThrow(() -> new RuntimeException("No group found"));
        User joiningUser = userRepository.findByUserEmail(userEmail).orElseThrow(() ->
                new RuntimeException("User not found")
        );
        groupChats.getUsers().add(joiningUser);
        joiningUser.getGroups().add(groupChats);
        repository.save(groupChats);
        userRepository.save(joiningUser);
        return true;
    }
}
