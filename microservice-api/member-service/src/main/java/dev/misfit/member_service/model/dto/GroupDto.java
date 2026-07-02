package dev.misfit.member_service.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupDto {
    private UUID id;
    private String name;
    private UUID createdBy;
    private String profileURL;
}