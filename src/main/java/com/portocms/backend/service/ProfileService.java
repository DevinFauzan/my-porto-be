package com.portocms.backend.service;

import com.portocms.backend.entity.Profile;
import com.portocms.backend.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    // Fungsi otomatis ambil data baris pertama, atau bikin baru jika belum ada data sama sekali
    public Profile getOrCreateProfile() {
        List<Profile> profiles = profileRepository.findAll();
        if (profiles.isEmpty()) {
            Profile defaultProfile = new Profile();
            defaultProfile.setFullName("Your Full Name");
            defaultProfile.setHeadline("Your Professional Headline");
            defaultProfile.setBio("Write your amazing professional story here...");
            defaultProfile.setLocation("Location, Country");
            return profileRepository.save(defaultProfile);
        }
        return profiles.get(0); // Ambil baris pertama dan satu-satunya
    }

    public Profile updateProfile(Profile updatedProfile) {
        Profile existingProfile = getOrCreateProfile();
        existingProfile.setFullName(updatedProfile.getFullName());
        existingProfile.setHeadline(updatedProfile.getHeadline());
        existingProfile.setBio(updatedProfile.getBio());
        existingProfile.setLocation(updatedProfile.getLocation());
        existingProfile.setAvatarUrl(updatedProfile.getAvatarUrl());
        return profileRepository.save(existingProfile);
    }
}