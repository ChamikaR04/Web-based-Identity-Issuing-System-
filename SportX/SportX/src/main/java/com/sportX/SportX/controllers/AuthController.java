package com.sportX.SportX.controllers;

// AuthController.java

import com.sportX.SportX.DTOs.authResponse;
import com.sportX.SportX.DTOs.LogInRequest;
import com.sportX.SportX.entities.Auth;
import com.sportX.SportX.interfaces.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<authResponse> login(@RequestBody LogInRequest loginRequest) {
        Optional<Auth> auth = authService.authenticate(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );

        if (auth.isPresent()) {
            authResponse response = new authResponse();
            response.setSuccess(true);
            response.setMessage("Login successful");
            // In a real application, you would generate a JWT token here
            response.setToken("generated-jwt-token");
            return ResponseEntity.ok(response);
        } else {
            authResponse response = new authResponse();
            response.setSuccess(false);
            response.setMessage("Invalid credentials");
            return ResponseEntity.status(401).body(response);
        }
    }

    @PostMapping("/change-password/{id}")
    public ResponseEntity<Boolean> changePassword(@PathVariable Long id, @RequestBody String newPassword) {
        boolean success = authService.changePassword(id, newPassword);
        return ResponseEntity.ok(success);
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<Auth> getAuthByMemberId(@PathVariable Long memberId) {
        return authService.getAuthByMemberId(memberId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
