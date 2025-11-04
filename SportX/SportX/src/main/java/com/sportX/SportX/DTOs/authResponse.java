package com.sportX.SportX.DTOs;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class authResponse {
    private String token;
    private String message;
    private boolean success;

    // Constructors, getters, and setters
}
