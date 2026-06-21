package com.manzur.service;

import com.manzur.entity.Prescription;
import java.util.List;
import java.util.UUID;

public interface PrescriptionService {
    Prescription createPrescription(Prescription prescription);
    Prescription getPrescription(UUID prescriptionId);
    List<Prescription> getUserPrescriptions(UUID userId);
    Prescription updatePrescription(UUID prescriptionId, Prescription prescriptionDetails);
    void deletePrescription(UUID prescriptionId);
}
