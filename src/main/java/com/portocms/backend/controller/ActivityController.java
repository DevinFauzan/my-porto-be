package com.portocms.backend.controller;

import com.portocms.backend.entity.Activity;
import com.portocms.backend.repository.CategoryRepository; // <-- Pastikan import ini bener
import com.portocms.backend.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "http://localhost:3000")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @Autowired
    private CategoryRepository categoryRepository; // <-- Ini sudah benar kamu panggil

    @GetMapping
    public List<Activity> getAll() {
        return activityService.getAllActivities();
    }

    @PostMapping
    public Activity create(@RequestBody Activity activity) {
        // KUNCI UTAMA: Cek jika frontend ngirim category dan id kategori-nya ada
        if (activity.getCategory() != null && activity.getCategory().getId() != null) {
            categoryRepository.findById(activity.getCategory().getId()).ifPresent(category -> {
                activity.setCategory(category); // Ikat data objek kategori asli ke activity sebelum di-save
            });
        }
        return activityService.saveActivity(activity);
    }

    @PutMapping("/{id}")
    public Activity update(@PathVariable UUID id, @RequestBody Activity activity) {
        // KUNCI UTAMA SAAT UPDATE: Lakukan hal yang sama biar pas di-edit kategorinya gak lepas jadi null
        if (activity.getCategory() != null && activity.getCategory().getId() != null) {
            categoryRepository.findById(activity.getCategory().getId()).ifPresent(category -> {
                activity.setCategory(category);
            });
        }
        return activityService.updateActivity(id, activity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        activityService.deleteActivity(id);
    }
}