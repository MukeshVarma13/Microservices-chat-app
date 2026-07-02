package dev.misfit.chat_service.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class  UserDto {
    private UUID id;
    private String firstName;
    private String lastName;
    private String uniqueName;
    private String profileURL;
}
