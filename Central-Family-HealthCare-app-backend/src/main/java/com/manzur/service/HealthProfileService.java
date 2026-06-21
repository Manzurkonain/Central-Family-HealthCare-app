package com.manzur.service;

import com.manzur.entity.HealthProfile;
import java.util.UUID;

public interface HealthProfileService {
    HealthProfile createHealthProfile(HealthProfile healthProfile);
    HealthProfile getHealthProfile(UUID userId);
    HealthProfile updateHealthProfile(UUID userId, HealthProfile healthProfileDetails);
    void deleteHealthProfile(UUID userId);
}
