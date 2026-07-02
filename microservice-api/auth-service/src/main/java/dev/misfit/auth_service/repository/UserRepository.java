package dev.misfit.auth_service.repository;

import dev.misfit.auth_service.model.entity.AuthUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<AuthUser, UUID> {

    Optional<AuthUser> findByUniqueName(String uniqueName);

    Optional<AuthUser> findByEmail(String email);

    boolean existsByEmail(String email);
}
