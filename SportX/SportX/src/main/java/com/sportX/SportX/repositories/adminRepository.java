package com.sportX.SportX.repositories;

// AdminRepository.java

import com.sportX.SportX.entities.admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface adminRepository extends JpaRepository<admin, Long> {
    Optional<admin> findByUsername(String username);
    Optional<admin> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
