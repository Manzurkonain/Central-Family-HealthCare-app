package com.manzur.service;

import com.manzur.entity.Family;
import java.util.UUID;

public interface FamilyService {
    Family createFamily(Family family, UUID creatorId);
    Family getFamilyById(UUID familyId);
    Family getCurrentUserFamily(UUID userId);
    Family updateFamily(UUID familyId, Family familyDetails);
    void deleteFamily(UUID familyId);
    String generateInviteCode(UUID familyId);
}
