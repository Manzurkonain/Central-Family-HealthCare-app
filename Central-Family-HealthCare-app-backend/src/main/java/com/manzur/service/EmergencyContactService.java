package com.manzur.service;

import com.manzur.entity.EmergencyContact;
import java.util.UUID;

public interface EmergencyContactService {
    EmergencyContact addEmergencyContact(EmergencyContact contact);
    EmergencyContact updateEmergencyContact(UUID contactId, EmergencyContact contactDetails);
    void deleteEmergencyContact(UUID contactId);
    byte[] generateEmergencyCard(UUID userId);
}
