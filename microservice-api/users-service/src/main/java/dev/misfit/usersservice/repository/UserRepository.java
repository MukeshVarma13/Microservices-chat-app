package dev.misfit.usersservice.repository;

import dev.misfit.usersservice.model.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUniqueName(String uniqueName);
    boolean existsByUniqueName(String uniqueName);
}
