package dev.misfit.chat_service.service.imlp;

import dev.misfit.chat_service.client.GroupClient;
import dev.misfit.chat_service.client.S3Client;
import dev.misfit.chat_service.client.UserClient;
import dev.misfit.chat_service.exception.BadCredentialsException;
import dev.misfit.chat_service.model.dto.ChatDto;
import dev.misfit.chat_service.model.dto.ChatRequest;
import dev.misfit.chat_service.model.dto.GroupDto;
import dev.misfit.chat_service.model.dto.UserDto;
import dev.misfit.chat_service.model.entity.Chat;
import dev.misfit.chat_service.model.enums.ContentType;
import dev.misfit.chat_service.repository.ChatRepository;
import dev.misfit.chat_service.service.ChatService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Service
public class ChatServiceImpl implements ChatService {

    private final ChatRepository chatRepository;
    private final UserClient userClient;
    private final GroupClient groupClient;
    private final S3Client s3Client;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatServiceImpl(ChatRepository chatRepository, UserClient userClient, GroupClient groupClient, S3Client s3Client, SimpMessagingTemplate messagingTemplate) {
        this.chatRepository = chatRepository;
        this.userClient = userClient;
        this.groupClient = groupClient;
        this.s3Client = s3Client;
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    @Transactional
    public ChatDto addMessage(String groupId, ChatRequest request, String uniqueName) {
        if (request.getType() != ContentType.TEXT) throw new BadCredentialsException("Content type isn't text.");
        UserDto sender = userClient.getUserByUniqueName(uniqueName);
        GroupDto group = groupClient.getGroup(groupId);
        Chat chat = chatRepository.save(new Chat(sender.getId(), group.getId(), ContentType.TEXT, request.getContent()));
        return new ChatDto(chat.getId(), chat.getContent(), chat.getType(), chat.getGroupId(), sender);
    }

    @Override
    @Transactional
    public ChatDto uploadFile(String groupId, String uniqueName, MultipartFile file) {
        UserDto sender = userClient.getUserByUniqueName(uniqueName);
        GroupDto group = groupClient.getGroup(groupId);

        String mimeType = file.getContentType();
        ContentType contentType = ContentType.FILE;

        if (mimeType != null) {
            if (mimeType.startsWith("image/")) contentType = ContentType.IMAGE;
            else if (mimeType.startsWith("video/")) contentType = ContentType.VIDEO;
            else if (mimeType.startsWith("audio/")) contentType = ContentType.AUDIO;
        }

        log.info("File type: {}", mimeType);
        String uploadedFilePath = s3Client.uploadFile(file);

        Chat chat = chatRepository.save(new Chat(sender.getId(), group.getId(), contentType, uploadedFilePath));
        ChatDto chatDto = new ChatDto(chat.getId(), chat.getContent(), chat.getType(), chat.getGroupId(), sender);

        messagingTemplate.convertAndSend(
                "/topic/group/" + groupId,
                chatDto
        );
        return chatDto;
    }
}
