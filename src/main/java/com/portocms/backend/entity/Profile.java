package com.portocms.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "profiles")
@Data
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName; // e.g. Nama Lengkap Kamu

    @Column(nullable = false)
    private String headline; // e.g. "IT Support Specialist | Computer Science Graduate"

    @Column(columnDefinition = "TEXT")
    private String bio; // Cerita singkat / About Me panjang tentang karirmu

    private String location; // e.g. "Jakarta, Indonesia"

    @Column(name = "avatar_url")
    private String avatarUrl; // URL Link foto profil kamu (bisa dari unavatar / github avatar dulu)
}