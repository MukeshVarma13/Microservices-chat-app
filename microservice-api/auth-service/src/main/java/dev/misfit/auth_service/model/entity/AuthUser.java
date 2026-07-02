package dev.misfit.auth_service.model.entity;

import dev.misfit.auth_service.model.enums.Provider;
import dev.misfit.auth_service.model.enums.Roles;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;

@Entity
@Table(name = "auth_users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class AuthUser implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true, nullable = false)
    private String uniqueName;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    @Enumerated(EnumType.ORDINAL)
    private Roles[] roles;
    private boolean isEnable;                           //If the user hasn't verified their email or if their account is deactivated.
    private boolean isLocked = true;                    //Set to true automatically if there are too many failed login attempts (Brute-force protection).
    private int failedLoginAttempts = 0;                //Tracks consecutive bad password entries.
    private Instant lockoutUntil;                       //The time when a temporarily locked account becomes free to try logging in again.
    private Instant createdAt;
    private Instant updatedAt;
    @Enumerated(EnumType.STRING)
    private Provider provider;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        if (createdAt == null) createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Arrays.stream(roles)
                .map(role -> new SimpleGrantedAuthority(role.name()))
                .toList();
    }

    @Override
    public String getUsername() {
        return this.uniqueName;       // CAUTION: This may cause problem stay noticed.
    }

    @Override
    public boolean isEnabled() {
        return this.isEnable;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.isLocked;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }
}
