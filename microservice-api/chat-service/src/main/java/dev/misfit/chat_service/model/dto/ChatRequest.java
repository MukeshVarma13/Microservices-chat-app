package dev.misfit.chat_service.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.misfit.chat_service.model.enums.ContentType;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChatRequest {
//    private String senderId;
    private String content;
    private ContentType type;
//    private UUID groupId;
}
