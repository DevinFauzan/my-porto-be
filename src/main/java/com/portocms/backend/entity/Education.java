package com.portocms.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "educations")
@Data
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String institution; // e.g. Universitas Trilogi atau CEP-CCIT UI

    @Column(nullable = false)
    private String degree; // e.g. Bachelor of Computer Science atau Professional Certificate

    @Column(name = "field_of_study")
    private String fieldOfStudy; // e.g. Information Technology

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "is_current")
    private boolean current; // true = masih kuliah/on-going, false = sudah lulus/certified

    @Column(columnDefinition = "TEXT")
    private String description; // Buat naruh IPK, judul skripsi, atau detail sertifikasi
}