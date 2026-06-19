package com.portocms.backend.controller;

import com.portocms.backend.entity.SocialMedia;
import com.portocms.backend.service.SocialMediaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/socials")
@CrossOrigin(origins = "http://localhost:3000")
public class SocialMediaController {

    @Autowired
    private SocialMediaService socialMediaService;

    @GetMapping
    public List<SocialMedia> getAll() {
        return socialMediaService.getAllSocials();
    }

    @PostMapping
    public SocialMedia create(@RequestBody SocialMedia socialMedia) {
        return socialMediaService.saveSocial(socialMedia);
    }

    @PutMapping("/{id}")
    public SocialMedia update(@PathVariable Long id, @RequestBody SocialMedia socialMedia) {
        return socialMediaService.updateSocial(id, socialMedia);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        socialMediaService.deleteSocial(id);
    }
}