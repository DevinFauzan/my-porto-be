package com.portocms.backend.service;

import com.portocms.backend.entity.Skill;
import com.portocms.backend.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public Skill saveSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    public Optional<Skill> getSkillById(Long id) {
        return skillRepository.findById(id);
    }

    public Skill updateSkill(Long id, Skill updatedSkill) {
        return skillRepository.findById(id).map(skill -> {
            skill.setName(updatedSkill.getName());
            skill.setCategory(updatedSkill.getCategory());
            skill.setPercentage(updatedSkill.getPercentage());
            skill.setLevel(updatedSkill.getLevel());
            return skillRepository.save(skill);
        }).orElseThrow(() -> new RuntimeException("Skill ID " + id + " tidak ditemukan"));
    }

    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }
}