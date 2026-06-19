package com.portocms.backend.controller;

import com.portocms.backend.entity.Profile;
import com.portocms.backend.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    // Cukup gunakan GET tanpa ID karena datanya single-record
    @GetMapping
    public Profile getProfile() {
        return profileService.getOrCreateProfile();
    }

    // Gunakan PUT langsung untuk update satu-satunya baris data profil tersebut
    @PutMapping
    public Profile updateProfile(@RequestBody Profile profile) {
        return profileService.updateProfile(profile);
    }
}