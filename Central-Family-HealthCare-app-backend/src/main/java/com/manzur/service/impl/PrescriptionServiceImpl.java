package com.manzur.service.impl;

import com.manzur.entity.Prescription;
import com.manzur.repository.PrescriptionRepository;
import com.manzur.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    @Override
    public Prescription createPrescription(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    @Override
    public Prescription getPrescription(UUID prescriptionId) {
        return prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new IllegalArgumentException("Prescription not found with id: " + prescriptionId));
    }

    @Override
    public List<Prescription> getUserPrescriptions(UUID userId) {
        return prescriptionRepository.findByUserId(userId);
    }

    @Override
    public Prescription updatePrescription(UUID prescriptionId, Prescription prescriptionDetails) {
        Prescription prescription = getPrescription(prescriptionId);
        prescription.setDoctorName(prescriptionDetails.getDoctorName());
        prescription.setHospitalName(prescriptionDetails.getHospitalName());
        prescription.setNotes(prescriptionDetails.getNotes());
        prescription.setFileUrl(prescriptionDetails.getFileUrl());
        return prescriptionRepository.save(prescription);
    }

    @Override
    public void deletePrescription(UUID prescriptionId) {
        Prescription prescription = getPrescription(prescriptionId);
        prescriptionRepository.delete(prescription);
    }
}
