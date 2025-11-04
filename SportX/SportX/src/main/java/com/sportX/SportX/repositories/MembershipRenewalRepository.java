package com.sportX.SportX.repositories;

// MembershipRenewalRepository.java

import  com.sportX.SportX.entities.MembershipRenewal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MembershipRenewalRepository extends JpaRepository<MembershipRenewal, Long> {
    List<MembershipRenewal> findByMemberId(Long memberId);
    List<MembershipRenewal> findByStatus(String status);
}
