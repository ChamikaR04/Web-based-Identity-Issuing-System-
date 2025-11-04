package com.sportX.SportX.interfaces;

// AdminService.java

import com.sportX.SportX.entities.admin;
import java.util.List;
import java.util.Optional;

public interface adminService {
    admin createAdmin(admin admin);
    Optional<admin> getAdminById(Long id);
    List<admin> getAllAdmins();
    admin updateAdmin(Long id, admin adminDetails);
    void deleteAdmin(Long id);
    Optional<admin> getAdminByUsername(String username);
    boolean existsByUsername(String username);
}
