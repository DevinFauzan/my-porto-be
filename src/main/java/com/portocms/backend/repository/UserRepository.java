package com.portocms.backend.repository;

import com.portocms.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    // Fungsi tambahan untuk validasi saat register
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}