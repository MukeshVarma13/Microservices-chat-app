package dev.misfit.member_service.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.misfit.member_service.model.enums.Role;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MemberDto {
    private String id;
    private UUID groupId;
    private UUID userId;
    private Role role = Role.MEMBER;
    private LocalDateTime joinedAt;
}
