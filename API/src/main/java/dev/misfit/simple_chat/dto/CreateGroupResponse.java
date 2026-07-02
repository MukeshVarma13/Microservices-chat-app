package dev.misfit.simple_chat.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateGroupResponse {
    private Long groupId;
    private String groupName;
    private String groupDescription;
}
