package com.portocms.backend.repository;

import com.portocms.backend.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, UUID> {
    // Kita bisa tambah pencarian berdasarkan kategori nanti
}