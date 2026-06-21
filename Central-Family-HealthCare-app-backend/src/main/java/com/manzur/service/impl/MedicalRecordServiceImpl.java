package com.manzur.service.impl;

import com.manzur.entity.MedicalRecord;
import com.manzur.repository.MedicalRecordRepository;
import com.manzur.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;

    @Override
    public MedicalRecord uploadMedicalRecord(MedicalRecord medicalRecord) {
        return medicalRecordRepository.save(medicalRecord);
    }

    @Override
    public MedicalRecord getMedicalRecord(UUID recordId) {
        return medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new IllegalArgumentException("Medical record not found with id: " + recordId));
    }

    @Override
    public List<MedicalRecord> getAllMedicalRecords(UUID userId) {
        return medicalRecordRepository.findByUserId(userId);
    }

    @Override
    public MedicalRecord updateMedicalRecord(UUID recordId, MedicalRecord medicalRecordDetails) {
        MedicalRecord record = getMedicalRecord(recordId);
        record.setTitle(medicalRecordDetails.getTitle());
        record.setDescription(medicalRecordDetails.getDescription());
        record.setRecordType(medicalRecordDetails.getRecordType());
        record.setFileUrl(medicalRecordDetails.getFileUrl());
        return medicalRecordRepository.save(record);
    }

    @Override
    public void deleteMedicalRecord(UUID recordId) {
        MedicalRecord record = getMedicalRecord(recordId);
        medicalRecordRepository.delete(record);
    }
}
