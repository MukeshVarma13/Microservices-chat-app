package dev.misfit.simple_chat.repository;

import dev.misfit.simple_chat.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Group, Long> {
}
