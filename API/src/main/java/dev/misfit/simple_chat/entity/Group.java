package dev.misfit.simple_chat.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "chat_groups")
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long groupId;

    @Column(unique = true)
    private String groupName;

    private String groupProfile;
    private String groupDescription;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL)
    private List<ChatMessage> messages;

    @ManyToMany(mappedBy = "groups", fetch = FetchType.LAZY)
    private List<User> users;
}
