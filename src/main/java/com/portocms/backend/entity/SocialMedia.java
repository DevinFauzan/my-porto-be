package com.portocms.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "social_medias")
@Data
public class SocialMedia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g. "LinkedIn", "GitHub", "Instagram"

    @Column(nullable = false, length = 500)
    private String url; // e.g. "https://linkedin.com/in/yourusername"

    private String icon; // e.g. "linkedin", "github", "globe" (buat mapping icon frontend)

    @Column(name = "is_active")
    private boolean active = true; // true = muncul di portofolio, false = disembunyikan
}