package dev.misfit.simple_chat.dto;

import dev.misfit.simple_chat.entity.MessageType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageRequest {
    private Long userId;
    private String message;
    private MessageType type;
}
