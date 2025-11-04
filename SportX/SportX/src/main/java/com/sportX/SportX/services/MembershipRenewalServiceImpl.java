package com.sportX.SportX.services;

// MembershipRenewalServiceImpl.java

import com.sportX.SportX.entities.Member;
import com.sportX.SportX.entities.MembershipRenewal;
import com.sportX.SportX.interfaces.MembershipRenewalService;
import com.sportX.SportX.repositories.MemberRepository;
import com.sportX.SportX.repositories.MembershipRenewalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MembershipRenewalServiceImpl implements MembershipRenewalService {

    @Autowired
    private MembershipRenewalRepository renewalRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public MembershipRenewal createRenewal(MembershipRenewal renewal) {
        Member member = memberRepository.findById(renewal.getMember().getId())
                .orElseThrow(() -> new RuntimeException("Member not found"));

        renewal.setRenewalDate(LocalDateTime.now());
        renewal.setPreviousExpiry(member.getMembershipEndDate().withHour(23).withMinute(59).withSecond(59));

        // Calculate new expiry date (extend by 1 year from current end date)
        renewal.setNewExpiry(member.getMembershipEndDate().plusYears(1).withHour(23).withMinute(59).withSecond(59));

        // Update member's membership end date
        member.setMembershipEndDate(renewal.getNewExpiry());
        memberRepository.save(member);

        return renewalRepository.save(renewal);
    }

    @Override
    public List<MembershipRenewal> getRenewalsByMemberId(Long memberId) {
        return renewalRepository.findByMemberId(memberId);
    }

    @Override
    public List<MembershipRenewal> getAllRenewals() {
        return renewalRepository.findAll();
    }

    @Override
    public MembershipRenewal updateRenewal(Long id, MembershipRenewal renewalDetails) {
        return renewalRepository.findById(id)
                .map(renewal -> {
                    renewal.setAmountPaid(renewalDetails.getAmountPaid());
                    renewal.setPaymentMethod(renewalDetails.getPaymentMethod());
                    renewal.setStatus(renewalDetails.getStatus());
                    return renewalRepository.save(renewal);
                })
                .orElseThrow(() -> new RuntimeException("Renewal record not found with id: " + id));
    }

    @Override
    public void deleteRenewal(Long id) {
        renewalRepository.deleteById(id);
    }

    @Override
    public List<MembershipRenewal> getRenewalsByStatus(String status) {
        return renewalRepository.findByStatus(status);
    }
}
