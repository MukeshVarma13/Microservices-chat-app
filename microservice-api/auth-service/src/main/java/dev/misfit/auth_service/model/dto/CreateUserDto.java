package dev.misfit.auth_service.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateUserDto {
    private UUID id;
    private String uniqueName;
    private String firstName;
    private String lastName;
}
