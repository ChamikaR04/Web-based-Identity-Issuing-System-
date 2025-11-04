package com.sportX.SportX.interfaces;

// AuthService.java;

import com.sportX.SportX.entities.Auth;
import java.util.Optional;

public interface AuthService {
    Auth createAuthRecord(Auth auth);
    Optional<Auth> getAuthById(Long id);
    Auth updateAuth(Long id, Auth authDetails);
    void deleteAuth(Long id);
    Optional<Auth> authenticate(String username, String password);
    Optional<Auth> getAuthByMemberId(Long memberId);
    boolean changePassword(Long id, String newPassword);
}