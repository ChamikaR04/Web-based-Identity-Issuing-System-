package com.sportX.SportX.services;

// AuthServiceImpl.java

import com.sportX.SportX.entities.Auth;
import com.sportX.SportX.interfaces.AuthService;
import com.sportX.SportX.repositories.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthRepository authRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Auth createAuthRecord(Auth auth) {
        if (authRepository.existsByUsername(auth.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        auth.setPasswordHash(passwordEncoder.encode(auth.getPasswordHash()));
        auth.setStatus("ACTIVE");
        return authRepository.save(auth);
    }

    @Override
    public Optional<Auth> getAuthById(Long id) {
        return authRepository.findById(id);
    }

    @Override
    public Auth updateAuth(Long id, Auth authDetails) {
        return authRepository.findById(id)
                .map(auth -> {
                    auth.setAuthMethod(authDetails.getAuthMethod());
                    auth.setStatus(authDetails.getStatus());
                    return authRepository.save(auth);
                })
                .orElseThrow(() -> new RuntimeException("Authentication record not found with id: " + id));
    }

    @Override
    public void deleteAuth(Long id) {
        authRepository.deleteById(id);
    }

    @Override
    public Optional<Auth> authenticate(String username, String password) {
        return authRepository.findByUsername(username)
                .filter(auth -> passwordEncoder.matches(password, auth.getPasswordHash()))
                .filter(auth -> "ACTIVE".equals(auth.getStatus()))
    .map(auth -> {
                    auth.setLastLogin(LocalDateTime.now());
                    return authRepository.save(auth);
                });
    }

    @Override
    public Optional<Auth> getAuthByMemberId(Long memberId) {
        return authRepository.findByMemberId(memberId);
    }

    @Override
    public boolean changePassword(Long id, String newPassword) {
        return authRepository.findById(id)
                .map(auth -> {
                    auth.setPasswordHash(passwordEncoder.encode(newPassword));
                    authRepository.save(auth);
                    return true;
                })
                .orElse(false);
    }
}