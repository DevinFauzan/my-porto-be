package com.portocms.backend.service;

import com.portocms.backend.entity.SocialMedia;
import com.portocms.backend.repository.SocialMediaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SocialMediaService {

    @Autowired
    private SocialMediaRepository socialMediaRepository;

    public List<SocialMedia> getAllSocials() {
        return socialMediaRepository.findAll();
    }

    public SocialMedia saveSocial(SocialMedia socialMedia) {
        return socialMediaRepository.save(socialMedia);
    }

    public Optional<SocialMedia> getSocialById(Long id) {
        return socialMediaRepository.findById(id);
    }

    public SocialMedia updateSocial(Long id, SocialMedia updatedSocial) {
        return socialMediaRepository.findById(id).map(social -> {
            social.setName(updatedSocial.getName());
            social.setUrl(updatedSocial.getUrl());
            social.setIcon(updatedSocial.getIcon());
            social.setActive(updatedSocial.isActive());
            return socialMediaRepository.save(social);
        }).orElseThrow(() -> new RuntimeException("Social Media ID " + id + " tidak ditemukan"));
    }

    public void deleteSocial(Long id) {
        socialMediaRepository.deleteById(id);
    }
}