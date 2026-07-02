package dev.misfit.groupsservice.repository;

import dev.misfit.groupsservice.model.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GroupRepository extends JpaRepository<Group, UUID> {
    List<Group> findAllByCreatedBy(UUID createdBy);
}
