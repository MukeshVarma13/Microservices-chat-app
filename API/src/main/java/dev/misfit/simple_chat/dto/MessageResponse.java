package dev.misfit.simple_chat.dto;

import dev.misfit.simple_chat.entity.MessageType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageResponse {
    private String message;
    private MessageType type;
    private String senderName;
    private String senderProfile;
    private LocalDateTime time;
}
