package com.manzur.service.impl;

import com.manzur.entity.*;
import com.manzur.repository.*;
import com.manzur.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final FamilyRepository familyRepository;
    private final FamilyMemberRepository familyMemberRepository;
    private final UserRepository userRepository;
    private final MedicineRepository medicineRepository;
    private final AppointmentRepository appointmentRepository;
    private final HealthProfileRepository healthProfileRepository;

    @Override
    public Map<String, Object> getFamilyDashboard(UUID familyId) {
        Family family = familyRepository.findById(familyId)
                .orElseThrow(() -> new IllegalArgumentException("Family not found with id: " + familyId));
        
        List<FamilyMember> members = familyMemberRepository.findByFamilyId(familyId);
        
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("familyId", familyId);
        dashboard.put("familyName", family.getFamilyName());
        dashboard.put("description", family.getDescription());
        dashboard.put("inviteCode", family.getInviteCode());
        dashboard.put("totalMembers", members.size());
        
        return dashboard;
    }

    @Override
    public Map<String, Object> getMemberDashboard(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
        
        List<Medicine> medicines = medicineRepository.findByUserId(userId);
        List<Appointment> appointments = appointmentRepository.findByUserId(userId);
        HealthProfile profile = healthProfileRepository.findByUserId(userId).orElse(null);

        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("userId", userId);
        dashboard.put("userName", user.getName());
        dashboard.put("email", user.getEmail());
        dashboard.put("medicineCount", medicines.size());
        dashboard.put("appointmentCount", appointments.size());
        dashboard.put("hasHealthProfile", profile != null);
        
        return dashboard;
    }

    @Override
    public Map<String, Object> getMedicineStatistics(UUID userId) {
        List<Medicine> medicines = medicineRepository.findByUserId(userId);
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalMedicines", medicines.size());
        stats.put("activeMedicinesCount", medicines.stream().filter(m -> m.getEndDate() == null || m.getEndDate().isAfter(java.time.LocalDate.now())).count());
        
        return stats;
    }

    @Override
    public Map<String, Object> getAppointmentStatistics(UUID userId) {
        List<Appointment> appointments = appointmentRepository.findByUserId(userId);
        
        long scheduledCount = appointments.stream().filter(a -> "SCHEDULED".equalsIgnoreCase(a.getStatus())).count();
        long completedCount = appointments.stream().filter(a -> "COMPLETED".equalsIgnoreCase(a.getStatus())).count();
        long cancelledCount = appointments.stream().filter(a -> "CANCELLED".equalsIgnoreCase(a.getStatus())).count();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalAppointments", appointments.size());
        stats.put("scheduledAppointments", scheduledCount);
        stats.put("completedAppointments", completedCount);
        stats.put("cancelledAppointments", cancelledCount);
        
        return stats;
    }

    @Override
    public Map<String, Object> getHealthSummary(UUID userId) {
        HealthProfile profile = healthProfileRepository.findByUserId(userId).orElse(null);
        
        Map<String, Object> summary = new HashMap<>();
        if (profile != null) {
            summary.put("bloodGroup", profile.getBloodGroup());
            summary.put("height", profile.getHeight());
            summary.put("weight", profile.getWeight());
            summary.put("bmi", calculateBmi(profile.getHeight(), profile.getWeight()));
            summary.put("allergies", profile.getAllergies());
            summary.put("chronicDiseases", profile.getChronicDiseases());
        } else {
            summary.put("message", "No health profile found");
        }
        
        return summary;
    }

    private Double calculateBmi(Double heightCm, Double weightKg) {
        if (heightCm == null || weightKg == null || heightCm <= 0) {
            return 0.0;
        }
        double heightM = heightCm / 100.0;
        return Math.round((weightKg / (heightM * heightM)) * 10.0) / 10.0;
    }
}
