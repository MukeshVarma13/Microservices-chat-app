package dev.misfit.member_service.service;

import dev.misfit.member_service.client.GroupClient;
import dev.misfit.member_service.client.UserClient;
import dev.misfit.member_service.exception.ResourceNotFoundException;
import dev.misfit.member_service.helper.UUIDHelper;
import dev.misfit.member_service.model.dto.GroupDto;
import dev.misfit.member_service.model.dto.MemberDto;
import dev.misfit.member_service.model.entity.Member;
import dev.misfit.member_service.model.enums.Role;
import dev.misfit.member_service.repository.MemberRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final UserClient userClient;
    private final GroupClient groupClient;
    private final ModelMapper modelMapper;

    public MemberServiceImpl(MemberRepository memberRepository, UserClient userClient, GroupClient groupClient, ModelMapper modelMapper) {
        this.memberRepository = memberRepository;
        this.userClient = userClient;
        this.groupClient = groupClient;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public MemberDto addMember(Member member) {

        List<Member> byGroupId = memberRepository.findByGroupId(member.getGroupId());
        List<Member> list = byGroupId.stream().filter(m -> m.getUserId().equals(member.getUserId())).toList();

        if (!list.isEmpty()) return modelMapper.map(list.getFirst(), MemberDto.class);

        userClient.getUser(UUIDHelper.parseUUID(member.getUserId()));
        GroupDto group = groupClient.getGroup(UUIDHelper.parseUUID(member.getGroupId()));

        if (group.getCreatedBy().equals(member.getUserId())) {
            member.setRole(Role.ADMIN);
        }

        member.setJoinedAt(LocalDateTime.now());
        Member savedMember = memberRepository.save(member);
        return modelMapper.map(savedMember, MemberDto.class);
    }

    @Override
    public MemberDto getMember(String memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found by id: " + memberId));
        return modelMapper.map(member, MemberDto.class);
    }

//    @Override
//    public MemberDto updateMember(Role memberRole) {
//
//        return null;
//    }

    @Override
    @Transactional
    public void deleteMember(String memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found by id: " + memberId));
        memberRepository.delete(member);
    }

    @Override
    public List<MemberDto> getAllMembers() {
        List<Member> allMembers = memberRepository.findAll();
        return allMembers.stream().map(member -> modelMapper.map(member, MemberDto.class)).toList();
    }

    @Override
    public List<MemberDto> getUserInGroups(String userId) {
        List<Member> byUserId = memberRepository.findByUserId(UUIDHelper.parseUUID(userId));
        return byUserId.stream().map(member -> modelMapper.map(member, MemberDto.class)).toList();
    }

    @Override
    public List<MemberDto> getMembersInGroup(String groupId) {
        List<Member> byGroupId = memberRepository.findByGroupId(UUIDHelper.parseUUID(groupId));
        return byGroupId.stream().map(member -> modelMapper.map(member, MemberDto.class)).toList();
    }
}
