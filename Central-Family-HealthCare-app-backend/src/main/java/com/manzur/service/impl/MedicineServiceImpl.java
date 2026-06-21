package com.manzur.service.impl;

import com.manzur.entity.Medicine;
import com.manzur.repository.MedicineRepository;
import com.manzur.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    @Override
    public Medicine addMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    @Override
    public List<Medicine> getMedicines(UUID userId) {
        return medicineRepository.findByUserId(userId);
    }

    @Override
    public Medicine updateMedicine(UUID medicineId, Medicine medicineDetails) {
        Medicine medicine = medicineRepository.findById(medicineId)
                .orElseThrow(() -> new IllegalArgumentException("Medicine not found with id: " + medicineId));
        medicine.setName(medicineDetails.getName());
        medicine.setDosage(medicineDetails.getDosage());
        medicine.setFrequency(medicineDetails.getFrequency());
        medicine.setStartDate(medicineDetails.getStartDate());
        medicine.setEndDate(medicineDetails.getEndDate());
        return medicineRepository.save(medicine);
    }

    @Override
    public void deleteMedicine(UUID medicineId) {
        Medicine medicine = medicineRepository.findById(medicineId)
                .orElseThrow(() -> new IllegalArgumentException("Medicine not found with id: " + medicineId));
        medicineRepository.delete(medicine);
    }
}
