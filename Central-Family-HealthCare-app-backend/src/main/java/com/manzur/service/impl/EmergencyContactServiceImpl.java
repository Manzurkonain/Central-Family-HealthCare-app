package com.manzur.service.impl;

import com.manzur.entity.EmergencyContact;
import com.manzur.entity.HealthProfile;
import com.manzur.entity.User;
import com.manzur.repository.EmergencyContactRepository;
import com.manzur.repository.HealthProfileRepository;
import com.manzur.repository.UserRepository;
import com.manzur.service.EmergencyContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class EmergencyContactServiceImpl implements EmergencyContactService {

    private final EmergencyContactRepository emergencyContactRepository;
    private final UserRepository userRepository;
    private final HealthProfileRepository healthProfileRepository;

    @Override
    public EmergencyContact addEmergencyContact(EmergencyContact contact) {
        return emergencyContactRepository.save(contact);
    }

    @Override
    public EmergencyContact updateEmergencyContact(UUID contactId, EmergencyContact contactDetails) {
        EmergencyContact contact = emergencyContactRepository.findById(contactId)
                .orElseThrow(() -> new IllegalArgumentException("Emergency contact not found with id: " + contactId));
        contact.setName(contactDetails.getName());
        contact.setRelation(contactDetails.getRelation());
        contact.setPhoneNumber(contactDetails.getPhoneNumber());
        return emergencyContactRepository.save(contact);
    }

    @Override
    public void deleteEmergencyContact(UUID contactId) {
        EmergencyContact contact = emergencyContactRepository.findById(contactId)
                .orElseThrow(() -> new IllegalArgumentException("Emergency contact not found with id: " + contactId));
        emergencyContactRepository.delete(contact);
    }

    @Override
    public byte[] generateEmergencyCard(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
        
        HealthProfile profile = healthProfileRepository.findByUserId(userId).orElse(null);
        List<EmergencyContact> contacts = emergencyContactRepository.findByUserId(userId);

        StringBuilder card = new StringBuilder();
        card.append("--- EMERGENCY MEDICAL CARD ---\n");
        card.append("Name: ").append(user.getName()).append("\n");
        card.append("Email: ").append(user.getEmail()).append("\n");
        if (profile != null) {
            card.append("Blood Group: ").append(profile.getBloodGroup()).append("\n");
            card.append("Height: ").append(profile.getHeight()).append(" cm\n");
            card.append("Weight: ").append(profile.getWeight()).append(" kg\n");
            card.append("Allergies: ").append(profile.getAllergies()).append("\n");
            card.append("Chronic Diseases: ").append(profile.getChronicDiseases()).append("\n");
        }
        card.append("Emergency Contacts:\n");
        if (contacts.isEmpty()) {
            card.append("None configured.\n");
        } else {
            for (EmergencyContact contact : contacts) {
                card.append("- ").append(contact.getName())
                    .append(" (").append(contact.getRelation()).append("): ")
                    .append(contact.getPhoneNumber()).append("\n");
            }
        }
        return card.toString().getBytes();
    }
}
