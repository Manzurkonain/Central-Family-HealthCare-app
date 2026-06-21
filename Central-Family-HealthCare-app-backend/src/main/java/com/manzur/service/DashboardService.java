package com.manzur.service;

import java.util.Map;
import java.util.UUID;

public interface DashboardService {
    Map<String, Object> getFamilyDashboard(UUID familyId);
    Map<String, Object> getMemberDashboard(UUID userId);
    Map<String, Object> getMedicineStatistics(UUID userId);
    Map<String, Object> getAppointmentStatistics(UUID userId);
    Map<String, Object> getHealthSummary(UUID userId);
}
