package com.sportX.SportX.interfaces;

// MembershipRenewalService.java

import com.sportX.SportX.entities.MembershipRenewal;
import java.util.List;

public interface MembershipRenewalService {
    MembershipRenewal createRenewal(MembershipRenewal renewal);
    List<MembershipRenewal> getRenewalsByMemberId(Long memberId);
    List<MembershipRenewal> getAllRenewals();
    MembershipRenewal updateRenewal(Long id, MembershipRenewal renewalDetails);
    void deleteRenewal(Long id);
    List<MembershipRenewal> getRenewalsByStatus(String status);
}
