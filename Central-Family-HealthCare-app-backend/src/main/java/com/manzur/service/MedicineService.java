package com.manzur.service;

import com.manzur.entity.Medicine;
import java.util.List;
import java.util.UUID;

public interface MedicineService {
    Medicine addMedicine(Medicine medicine);
    List<Medicine> getMedicines(UUID userId);
    Medicine updateMedicine(UUID medicineId, Medicine medicineDetails);
    void deleteMedicine(UUID medicineId);
}
