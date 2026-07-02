package dev.misfit.chat_service.service;

import dev.misfit.chat_service.model.dto.ChatDto;
import dev.misfit.chat_service.model.dto.ChatRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface ChatService {
    ChatDto addMessage(String groupId, ChatRequest request, String uniqueName);
    ChatDto uploadFile(String groupId, String uniqueName, MultipartFile file);
}
