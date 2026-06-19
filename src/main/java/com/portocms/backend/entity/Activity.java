package com.portocms.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "activities")
@Data // Bersih tanpa @JsonIdentityInfo
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    private String title;
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDate startDate;
    private LocalDate endDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id") // Polosan tanpa @JsonBackReference atau info lainnya
    private Category category;
}