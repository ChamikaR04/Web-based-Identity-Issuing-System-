package com.sportX.SportX.DTOs;

// MemberDTO.java
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class MemberDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private String address;
    private LocalDate membershipStartDate;
    private LocalDate membershipEndDate;
    private String membershipType;
    private String status;

    // Constructors, getters, and setters
}