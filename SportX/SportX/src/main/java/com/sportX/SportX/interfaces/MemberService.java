package com.sportX.SportX.interfaces;

// MemberService.java

import com.sportX.SportX.entities.Member;
import java.util.List;
import java.util.Optional;

public interface MemberService {
    Member createMember(Member member);
    Optional<Member> getMemberById(Long id);
    List<Member> getAllMembers();
    Member updateMember(Long id, Member memberDetails);
    void deleteMember(Long id);
    List<Member> getMembersByStatus(String status);
    List<Member> getMembersByType(String membershipType);
    boolean existsByEmail(String email);
}
