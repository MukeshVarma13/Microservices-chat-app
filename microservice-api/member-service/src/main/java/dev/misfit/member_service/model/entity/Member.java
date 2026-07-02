package dev.misfit.member_service.model.entity;

import com.mongodb.lang.NonNull;
import dev.misfit.member_service.model.enums.Role;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

@Document(collection = "members")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Member {
    @Id
    private String id;
    @NonNull
    private UUID groupId;
    @NonNull
    private UUID userId;
    private Role role = Role.MEMBER;
    private LocalDateTime joinedAt;
}
