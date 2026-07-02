package dev.misfit.member_service.repository;

import dev.misfit.member_service.model.entity.Member;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MemberRepository extends MongoRepository<Member, String> {
    List<Member> findAllByGroupId(UUID groupId);
    List<Member> findAllByUserId(UUID userId);
    List<Member> findByGroupId(UUID groupId);
    List<Member> findByUserId(UUID userId);
}
