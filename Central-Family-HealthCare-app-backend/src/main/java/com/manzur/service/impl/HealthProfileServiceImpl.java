package com.manzur.service.impl;

import com.manzur.entity.HealthProfile;
import com.manzur.repository.HealthProfileRepository;
import com.manzur.service.HealthProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class HealthProfileServiceImpl implements HealthProfileService {

    private final HealthProfileRepository healthProfileRepository;

    @Override
    public HealthProfile createHealthProfile(HealthProfile healthProfile) {
        if (healthProfileRepository.findByUserId(healthProfile.getUserId()).isPresent()) {
            throw new IllegalArgumentException("Health profile already exists for user: " + healthProfile.getUserId());
        }
        return healthProfileRepository.save(healthProfile);
    }

    @Override
    public HealthProfile getHealthProfile(UUID userId) {
        return healthProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Health profile not found for user: " + userId));
    }

    @Override
    public HealthProfile updateHealthProfile(UUID userId, HealthProfile healthProfileDetails) {
        HealthProfile healthProfile = getHealthProfile(userId);
        healthProfile.setBloodGroup(healthProfileDetails.getBloodGroup());
        healthProfile.setHeight(healthProfileDetails.getHeight());
        healthProfile.setWeight(healthProfileDetails.getWeight());
        healthProfile.setAllergies(healthProfileDetails.getAllergies());
        healthProfile.setChronicDiseases(healthProfileDetails.getChronicDiseases());
        healthProfile.setEmergencyContact(healthProfileDetails.getEmergencyContact());
        return healthProfileRepository.save(healthProfile);
    }

    @Override
    public void deleteHealthProfile(UUID userId) {
        HealthProfile healthProfile = getHealthProfile(userId);
        healthProfileRepository.delete(healthProfile);
    }
}
