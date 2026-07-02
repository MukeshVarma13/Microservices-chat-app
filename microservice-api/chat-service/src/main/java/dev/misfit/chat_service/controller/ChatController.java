package dev.misfit.chat_service.controller;

import dev.misfit.chat_service.model.dto.ChatDto;
import dev.misfit.chat_service.model.dto.ChatRequest;
import dev.misfit.chat_service.service.ChatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @MessageMapping("/sendMessage/{groupId}")
    @SendTo("/topic/group/{groupId}")
    public ChatDto groupMessage(@DestinationVariable String groupId, ChatRequest request, @Header("uniqueName") String uniqueName) {
        return chatService.addMessage(groupId, request, uniqueName);
    }

    @PostMapping("/upload/{groupId}")
    public ResponseEntity<ChatDto> upload(
            @PathVariable String groupId,
            @RequestParam("file") MultipartFile file,
            @RequestHeader("uniqueName") String uniqueName
    ) {
        return new ResponseEntity<>(chatService.uploadFile(groupId, uniqueName, file), HttpStatus.OK);
    }
}
