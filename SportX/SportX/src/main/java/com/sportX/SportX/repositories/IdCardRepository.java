package com.sportX.SportX.repositories;

import com.sportX.SportX.entities.IdCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface IdCardRepository extends JpaRepository<IdCard, Long> {
    Optional<IdCard> findByCardNumber(String cardNumber);
    Optional<IdCard> findByMemberId(Long memberId);
    Optional<IdCard> findByQrCode(String qrCode);
}
