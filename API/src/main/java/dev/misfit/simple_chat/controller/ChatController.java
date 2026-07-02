package dev.misfit.simple_chat.controller;

import dev.misfit.simple_chat.service.ChatService;
import dev.misfit.simple_chat.dto.MessageRequest;
import dev.misfit.simple_chat.dto.MessageResponse;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    @MessageMapping("/sendMessage/{groupId}")
    @SendTo("/topic/group/{groupId}")
    public MessageResponse message(
            @DestinationVariable Long groupId,
            MessageRequest messageRequest
    ) {
        return service.addMessage(groupId, messageRequest);
    }
}
