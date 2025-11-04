package com.sportX.SportX.repositories;

// AuthRepository.java

import com.sportX.SportX.entities.Auth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AuthRepository extends JpaRepository<Auth, Long> {
    Optional<Auth> findByUsername(String username);
    Optional<Auth> findByMemberId(Long memberId);
    boolean existsByUsername(String username);
}