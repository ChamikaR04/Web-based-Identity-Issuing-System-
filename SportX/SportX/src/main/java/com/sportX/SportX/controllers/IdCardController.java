package com.sportX.SportX.controllers;

// IdCardController.java

import com.sportX.SportX.entities.IdCard;
import com.sportX.SportX.interfaces.IdCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/id-cards")
public class IdCardController {

    @Autowired
    private IdCardService idCardService;

    @PostMapping("/generate/{memberId}")
    public ResponseEntity<IdCard> generateIdCard(@PathVariable Long memberId) {
        try {
            IdCard idCard = idCardService.generateIdCard(memberId);
            return ResponseEntity.ok(idCard);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<IdCard> getIdCardById(@PathVariable Long id) {
        return idCardService.getIdCardById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<IdCard> getIdCardByMemberId(@PathVariable Long memberId) {
        return idCardService.getIdCardByMemberId(memberId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<IdCard> updateIdCard(@PathVariable Long id, @RequestBody IdCard idCardDetails) {

    }

    @PostMapping("/deactivate/{id}")
    public ResponseEntity<Void> deactivateIdCard(@PathVariable Long id) {
        idCardService.deactivateIdCard(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/verify/{cardNumber}")
    public ResponseEntity<IdCard> verifyIdCard(@PathVariable String cardNumber) {
        return idCardService.verifyIdCard(cardNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/qr/{qrCode}")
    public ResponseEntity<IdCard> getIdCardByQrCode(@PathVariable String qrCode) {
        return idCardService.getIdCardByQrCode(qrCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
