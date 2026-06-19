package com.portocms.backend.service;

import com.portocms.backend.entity.Activity;
import com.portocms.backend.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    public List<Activity> getAllActivities() {
        return activityRepository.findAll();
    }

    public Activity saveActivity(Activity activity) {
        return activityRepository.save(activity);
    }

    // Update Activity
    public Activity updateActivity(UUID id, Activity newActivity) {
        return activityRepository.findById(id)
                .map(activity -> {
                    activity.setTitle(newActivity.getTitle());
                    activity.setCategory(newActivity.getCategory());
                    activity.setLocation(newActivity.getLocation());
                    activity.setDescription(newActivity.getDescription());
                    activity.setStartDate(newActivity.getStartDate());
                    activity.setEndDate(newActivity.getEndDate());
                    return activityRepository.save(activity);
                }).orElseThrow(() -> new RuntimeException("Activity tidak ditemukan"));
    }

    // Delete Activity
    public void deleteActivity(UUID id) {
        activityRepository.deleteById(id);
    }
}