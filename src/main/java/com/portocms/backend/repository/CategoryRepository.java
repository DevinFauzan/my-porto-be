package com.portocms.backend.repository;

import com.portocms.backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findBySlug(String slug); // Berguna untuk fetch di Next.js nanti berdasarkan URL slug
}