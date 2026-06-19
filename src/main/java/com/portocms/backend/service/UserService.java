package com.portocms.backend.service;

import com.portocms.backend.entity.User;
import com.portocms.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired // <--- WAJIB DITAMBAHKAN DI SINI
    private PasswordEncoder passwordEncoder;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User registerNewUser(User user) {
        // 1. Cek apakah username sudah ada
        if(userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username sudah dipakai!");
        }

        // 2. Hash password-nya (Cukup satu kali saja)
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));

        // 3. Simpan ke database
        return userRepository.save(user);
    }
    public User login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan!"));

        // Mencocokkan password mentah dengan hash di DB
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new RuntimeException("Password salah!");
        }

        return user;
    }
}