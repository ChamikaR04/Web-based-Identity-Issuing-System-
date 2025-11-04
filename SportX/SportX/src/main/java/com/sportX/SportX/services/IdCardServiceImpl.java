package com.sportX.SportX.services;

// IdCardServiceImpl.java

import com.sportX.SportX.entities.IdCard;
import com.sportX.SportX.entities.Member;
import com.sportX.SportX.interfaces.IdCardService;
import com.sportX.SportX.repositories.IdCardRepository;
import com.sportX.SportX.repositories.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class IdCardServiceImpl implements IdCardService {

    @Autowired
    private IdCardRepository idCardRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public IdCard generateIdCard(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + memberId));

        // Check if member already has an active ID card
        Optional<IdCard> existingCard = idCardRepository.findByMemberId(memberId);
        if (existingCard.isPresent() && "ACTIVE".equals(existingCard.get().getStatus())) {
            throw new RuntimeException("Member already has an active ID card");
        }

        IdCard idCard = new IdCard();
        idCard.setCardNumber(generateCardNumber());
        idCard.setIssueDate(LocalDateTime.now());
        idCard.setExpirationDate(member.getMembershipEndDate().withHour(23).withMinute(59).withSecond(59));
        idCard.setStatus("ACTIVE");
        idCard.setMember(member);
        idCard.setQrCode(UUID.randomUUID().toString());
        // In a real application, you would generate and store a photo URL

        return idCardRepository.save(idCard);
    }

    @Override
    public Optional<IdCard> getIdCardById(Long id) {
        return idCardRepository.findById(id);
    }

    @Override
    public Optional<IdCard> getIdCardByMemberId(Long memberId) {
        return idCardRepository.findByMemberId(memberId);
    }

    @Override
    public IdCard updateIdCard(Long id, IdCard idCardDetails) {
        return idCardRepository.findById(id)
                .map(idCard -> {
                    idCard.setStatus(idCardDetails.getStatus());
                    idCard.setExpirationDate(idCardDetails.getExpirationDate());
                    return idCardRepository.save(idCard);
                })
                .orElseThrow(() -> new RuntimeException("ID Card not found with id: " + id));
    }

    @Override
    public void deactivateIdCard(Long id) {
        idCardRepository.findById(id)
                .ifPresent(idCard -> {
                    idCard.setStatus("INACTIVE");
                    idCardRepository.save(idCard);
                });
    }

    @Override
    public Optional<IdCard> verifyIdCard(String cardNumber) {
        return idCardRepository.findByCardNumber(cardNumber)
                .filter(idCard -> "ACTIVE".equals(idCard.getStatus()))
                .filter(idCard -> idCard.getExpirationDate().isAfter(LocalDateTime.now()));
    }

    @Override
    public Optional<IdCard> getIdCardByQrCode(String qrCode) {
        return idCardRepository.findByQrCode(qrCode);
    }

    private String generateCardNumber() {
        return "SC" + System.currentTimeMillis() + (int)(Math.random() * 1000);
    }
}
