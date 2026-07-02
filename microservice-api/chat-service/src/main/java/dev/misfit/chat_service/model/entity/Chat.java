package dev.misfit.chat_service.model.entity;

import dev.misfit.chat_service.model.enums.ContentType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document("chats")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Chat {
    @Id
    private String id;
    @NonNull
    private String content;
    @NonNull
    private ContentType type;
    @NonNull
    private UUID groupId;
    @NonNull
    private UUID senderId;

    public Chat(@NonNull UUID senderId, @NonNull UUID groupId, @NonNull ContentType type, @NonNull String content) {
        this.senderId = senderId;
        this.groupId = groupId;
        this.type = type;
        this.content = content;
    }
}
