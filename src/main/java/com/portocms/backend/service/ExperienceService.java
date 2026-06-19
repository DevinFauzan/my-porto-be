package com.portocms.backend.service;

import com.portocms.backend.entity.Experience;
import com.portocms.backend.repository.ExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    public List<Experience> getAllExperiences() {
        return experienceRepository.findAll();
    }

    public Experience saveExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    public Optional<Experience> getExperienceById(Long id) {
        return experienceRepository.findById(id);
    }

    public Experience updateExperience(Long id, Experience updatedExp) {
        return experienceRepository.findById(id).map(exp -> {
            exp.setCompanyName(updatedExp.getCompanyName());
            exp.setRole(updatedExp.getRole());
            exp.setLocation(updatedExp.getLocation());
            exp.setStartDate(updatedExp.getStartDate());

            // Sesuaikan pemanggilan method-nya di sini
            exp.setEndDate(updatedExp.isCurrent() ? null : updatedExp.getEndDate());
            exp.setCurrent(updatedExp.isCurrent());

            exp.setDescription(updatedExp.getDescription());
            return experienceRepository.save(exp);
        }).orElseThrow(() -> new RuntimeException("Experience ID " + id + " tidak ditemukan"));
    }

    public void deleteExperience(Long id) {
        experienceRepository.deleteById(id);
    }
}