package com.manzur.service;

import com.manzur.entity.MedicalRecord;
import java.util.List;
import java.util.UUID;

public interface MedicalRecordService {
    MedicalRecord uploadMedicalRecord(MedicalRecord medicalRecord);
    MedicalRecord getMedicalRecord(UUID recordId);
    List<MedicalRecord> getAllMedicalRecords(UUID userId);
    MedicalRecord updateMedicalRecord(UUID recordId, MedicalRecord medicalRecordDetails);
    void deleteMedicalRecord(UUID recordId);
}
