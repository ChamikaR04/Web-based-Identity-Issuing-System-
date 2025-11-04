package com.sportX.SportX.services;

// AdminServiceImpl.java

import com.sportX.SportX.entities.admin;
import com.sportX.SportX.interfaces.adminService;
import com.sportX.SportX.repositories.adminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class adminServiceImpl implements adminService {

    @Autowired
    private adminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public admin createAdmin(admin admin) {
        if (adminRepository.existsByUsername(admin.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (adminRepository.existsByEmail(admin.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        return adminRepository.save(admin);
    }

    @Override
    public Optional<admin> getAdminById(Long id) {
        return adminRepository.findById(id);
    }

    @Override
    public List<admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public admin updateAdmin(Long id, admin adminDetails) {
        return adminRepository.findById(id)
                .map(admin -> {
                    admin.setUsername(adminDetails.getUsername());
                    admin.setEmail(adminDetails.getEmail());
                    admin.setRole(adminDetails.getRole());

                    if (adminDetails.getPassword() != null && !adminDetails.getPassword().isEmpty()) {
                        admin.setPassword(passwordEncoder.encode(adminDetails.getPassword()));
                    }

                    return adminRepository.save(admin);
                })
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
    }

    @Override
    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }

    @Override
    public Optional<admin> getAdminByUsername(String username) {
        return adminRepository.findByUsername(username);
    }

    @Override
    public boolean existsByUsername(String username) {
        return adminRepository.existsByUsername(username);
    }
}