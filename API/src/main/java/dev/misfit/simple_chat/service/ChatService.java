package dev.misfit.simple_chat.service;

import dev.misfit.simple_chat.dto.MessageRequest;
import dev.misfit.simple_chat.dto.MessageResponse;
import org.springframework.stereotype.Service;

@Service
public interface ChatService {
    MessageResponse addMessage(Long groupId, MessageRequest messageRequest);
}
