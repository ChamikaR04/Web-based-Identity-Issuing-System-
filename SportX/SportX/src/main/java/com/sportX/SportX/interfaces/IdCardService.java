package com.sportX.SportX.interfaces;


// IdCardService.java

import com.sportX.SportX.entities.IdCard;
import java.util.Optional;

public interface IdCardService {
    IdCard generateIdCard(Long memberId);
    Optional<IdCard> getIdCardById(Long id);
    Optional<IdCard> getIdCardByMemberId(Long memberId);
    IdCard updateIdCard(Long id, IdCard idCardDetails);
    void deactivateIdCard(Long id);
    Optional<IdCard> verifyIdCard(String cardNumber);
    Optional<IdCard> getIdCardByQrCode(String qrCode);
}
