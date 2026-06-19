package com.portocms.backend.controller;

import com.portocms.backend.entity.Experience;
import com.portocms.backend.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experiences")
@CrossOrigin(origins = "http://localhost:3000") // Biar ga kena blokir CORS Next.js
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    @GetMapping
    public List<Experience> getAll() {
        return experienceService.getAllExperiences();
    }

    @PostMapping
    public Experience create(@RequestBody Experience experience) {
        return experienceService.saveExperience(experience);
    }

    @PutMapping("/{id}")
    public Experience update(@PathVariable Long id, @RequestBody Experience experience) {
        return experienceService.updateExperience(id, experience);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        experienceService.deleteExperience(id);
    }
}