package dev.misfit.simple_chat.service;

import dev.misfit.simple_chat.dto.CreateGroupRequest;
import dev.misfit.simple_chat.dto.CreateGroupResponse;
import dev.misfit.simple_chat.dto.MessageResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface GroupService {
    CreateGroupResponse createGroup(CreateGroupRequest request);
    List<MessageResponse> getChatsOfTheGroup(long groupId);
    Boolean joinGroup(long groupId, String userEmail);
}
