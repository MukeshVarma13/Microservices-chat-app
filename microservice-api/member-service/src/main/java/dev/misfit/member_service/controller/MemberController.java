package dev.misfit.member_service.controller;

import dev.misfit.member_service.model.dto.MemberDto;
import dev.misfit.member_service.model.entity.Member;
import dev.misfit.member_service.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/member")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/save")
    public ResponseEntity<MemberDto> createMember(@RequestBody Member member) {
        return new ResponseEntity<>(memberService.addMember(member), HttpStatus.OK);
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<MemberDto> getMember(@PathVariable String memberId) {
        return new ResponseEntity<>(memberService.getMember(memberId), HttpStatus.OK);
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteMember(@PathVariable String memberId) {
        memberService.deleteMember(memberId);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @GetMapping("/user-in-groups/{userId}")
    public ResponseEntity<List<MemberDto>> getUserInGroups(@PathVariable String userId) {
        return new ResponseEntity<>(memberService.getUserInGroups(userId), HttpStatus.OK);
    }

    @GetMapping("/members-in-group/{groupId}")
    public ResponseEntity<List<MemberDto>> getMembersInGroup(@PathVariable String groupId) {
        return new ResponseEntity<>(memberService.getMembersInGroup(groupId), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<MemberDto>> getAllMembers() {
        return new ResponseEntity<>(memberService.getAllMembers(), HttpStatus.OK);
    }
}
