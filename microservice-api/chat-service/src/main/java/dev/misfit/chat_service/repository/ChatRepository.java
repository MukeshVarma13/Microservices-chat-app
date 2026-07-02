package dev.misfit.chat_service.repository;

import dev.misfit.chat_service.model.entity.Chat;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.UUID;

public interface ChatRepository extends MongoRepository<Chat, String> {
    List<Chat> findByGroupId(UUID groupId);
}
