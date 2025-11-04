package com.sportX.SportX.services;

// MemberServiceImpl.java

import com.sportX.SportX.entities.Member;
import com.sportX.SportX.interfaces.MemberService;
import com.sportX.SportX.repositories.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public Optional<Member> getMemberById(Long id) {
        return memberRepository.findById(id);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public Member updateMember(Long id, Member memberDetails) {
        return memberRepository.findById(id)
                .map(member -> {
                    member.setFirstName(memberDetails.getFirstName());
                    member.setLastName(memberDetails.getLastName());
                    member.setEmail(memberDetails.getEmail());
                    member.setPhone(memberDetails.getPhone());
                    member.setDateOfBirth(memberDetails.getDateOfBirth());
                    member.setAddress(memberDetails.getAddress());
                    member.setMembershipType(memberDetails.getMembershipType());
                    member.setStatus(memberDetails.getStatus());
                    return memberRepository.save(member);
                })
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }

    @Override
    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }

    @Override
    public List<Member> getMembersByStatus(String status) {
        return memberRepository.findByStatus(status);
    }

    @Override
    public List<Member> getMembersByType(String membershipType) {
        return memberRepository.findByMembershipType(membershipType);
    }

    @Override
    public boolean existsByEmail(String email) {
        return memberRepository.existsByEmail(email);
    }
}
