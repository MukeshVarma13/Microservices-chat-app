package dev.misfit.simple_chat.repository;

import dev.misfit.simple_chat.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatRepository extends JpaRepository<ChatMessage, Long> {
}
