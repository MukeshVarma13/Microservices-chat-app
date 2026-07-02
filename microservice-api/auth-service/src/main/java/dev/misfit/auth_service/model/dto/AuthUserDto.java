package dev.misfit.auth_service.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.misfit.auth_service.model.enums.Provider;
import dev.misfit.auth_service.model.enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
//@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthUserDto {
    private UUID id;
    private String uniqueName;
    private String email;
    private Roles[] roles;
    private boolean isEnable;
    private boolean isLocked;
    private Provider provider;
    private String firstName;
    private String lastName;
    private String profileURL;
}
