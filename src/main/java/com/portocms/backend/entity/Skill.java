package com.portocms.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "skills")
@Data
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g. "Spring Boot", "Next.js", "Cisco Routing"

    @Column(nullable = false)
    private String category; // e.g. "Backend", "Frontend", "Networking", "Tools"

    private int percentage; // e.g. 85 (buat indikator progress bar keahlian 0-100%)

    @Column(name = "level")
    private String level; // e.g. "Beginner", "Intermediate", "Advanced"
}