package dev.misfit.usersservice.model.entity;

import dev.misfit.usersservice.model.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "users")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = true)
    private String lastName;
    @Column(unique = true, nullable = false)
    private String uniqueName;
    private String profileURL;
    @Enumerated(EnumType.STRING)
    private Status status;
}
