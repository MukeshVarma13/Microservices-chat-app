package dev.misfit.member_service.service;

import dev.misfit.member_service.model.dto.MemberDto;
import dev.misfit.member_service.model.entity.Member;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MemberService {
    MemberDto addMember(Member member);
    MemberDto getMember(String memberId);
    void deleteMember(String memberId);
    List<MemberDto> getAllMembers();
    List<MemberDto> getUserInGroups(String userId);
    List<MemberDto> getMembersInGroup(String groupId);
}
