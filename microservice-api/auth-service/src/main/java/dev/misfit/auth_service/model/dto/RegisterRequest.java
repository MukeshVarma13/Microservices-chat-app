package dev.misfit.auth_service.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RegisterRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
}
