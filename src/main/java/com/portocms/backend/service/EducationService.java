package com.portocms.backend.service;

import com.portocms.backend.entity.Education;
import com.portocms.backend.repository.EducationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EducationService {

    @Autowired
    private EducationRepository educationRepository;

    public List<Education> getAllEducations() {
        return educationRepository.findAll();
    }

    public Education saveEducation(Education education) {
        return educationRepository.save(education);
    }

    public Optional<Education> getEducationById(Long id) {
        return educationRepository.findById(id);
    }

    public Education updateEducation(Long id, Education updatedEdu) {
        return educationRepository.findById(id).map(edu -> {
            edu.setInstitution(updatedEdu.getInstitution());
            edu.setDegree(updatedEdu.getDegree());
            edu.setFieldOfStudy(updatedEdu.getFieldOfStudy());
            edu.setStartDate(updatedEdu.getStartDate());
            edu.setEndDate(updatedEdu.isCurrent() ? null : updatedEdu.getEndDate());
            edu.setCurrent(updatedEdu.isCurrent());
            edu.setDescription(updatedEdu.getDescription());
            return educationRepository.save(edu);
        }).orElseThrow(() -> new RuntimeException("Education ID " + id + " tidak ditemukan"));
    }

    public void deleteEducation(Long id) {
        educationRepository.deleteById(id);
    }
}