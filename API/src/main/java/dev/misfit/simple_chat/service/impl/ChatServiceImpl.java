package dev.misfit.simple_chat.service.impl;

import dev.misfit.simple_chat.service.ChatService;
import dev.misfit.simple_chat.dto.MessageRequest;
import dev.misfit.simple_chat.dto.MessageResponse;
import dev.misfit.simple_chat.entity.ChatMessage;
import dev.misfit.simple_chat.entity.Group;
import dev.misfit.simple_chat.entity.User;
import dev.misfit.simple_chat.repository.ChatRepository;
import dev.misfit.simple_chat.repository.GroupRepository;
import dev.misfit.simple_chat.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ChatServiceImpl implements ChatService {

    private final UserRepository userRepository;
    private final ChatRepository chatRepository;
    private final GroupRepository groupRepository;

    public ChatServiceImpl(UserRepository userRepository, ChatRepository chatRepository, GroupRepository groupRepository) {
        this.userRepository = userRepository;
        this.chatRepository = chatRepository;
        this.groupRepository = groupRepository;
    }

    @Override
    @Transactional
    public MessageResponse addMessage(Long groupId, MessageRequest messageRequest) {
        User messageUser = userRepository.findById(messageRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        if(!group.getUsers().contains(messageUser)) {
            // join the group to message in the group
            throw new RuntimeException("User not part of group");
        }

        ChatMessage message = convertToChatMessage(messageRequest, messageUser, group);
        chatRepository.save(message);
        groupRepository.save(group);
        userRepository.save(messageUser);
        return MessageResponse.builder()
                .message(message.getContent())
                .senderName(messageUser.getUserName())
                .senderProfile(messageUser.getUserProfile())
                .type(message.getMessageType())
                .time(message.getTimeStamp())
                .build();
    }

    private ChatMessage convertToChatMessage(MessageRequest messageRequest, User user, Group group) {
        return ChatMessage.builder()
                .messageType(messageRequest.getType())
                .content(messageRequest.getMessage())
                .sender(user)
                .timeStamp(LocalDateTime.now())
                .group(group)
                .build();
    }
}
