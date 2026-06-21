package com.manzur.service.impl;

import com.manzur.entity.Family;
import com.manzur.entity.FamilyMember;
import com.manzur.entity.User;
import com.manzur.enums.Role;
import com.manzur.repository.FamilyMemberRepository;
import com.manzur.repository.FamilyRepository;
import com.manzur.repository.UserRepository;
import com.manzur.service.FamilyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FamilyServiceImpl implements FamilyService {

    private final FamilyRepository familyRepository;
    private final FamilyMemberRepository familyMemberRepository;
    private final UserRepository userRepository;

    @Override
    public Family createFamily(Family family, UUID creatorId) {
        User user = userRepository.findById(creatorId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + creatorId));

        String inviteCode = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        family.setInviteCode(inviteCode);
        family.setCreatedBy(user);
        Family savedFamily = familyRepository.save(family);

        // Add creator as ADMIN member
        FamilyMember creatorMember = FamilyMember.builder()
                .family(savedFamily)
                .user(user)
                .role(Role.ADMIN)
                .build();
        familyMemberRepository.save(creatorMember);

        return savedFamily;
    }

    @Override
    public Family getFamilyById(UUID familyId) {
        return familyRepository.findById(familyId)
                .orElseThrow(() -> new IllegalArgumentException("Family not found with id: " + familyId));
    }

    @Override
    public Family getCurrentUserFamily(UUID userId) {
        FamilyMember member = familyMemberRepository.findByUserId(userId).stream().findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User is not a member of any family"));
        return getFamilyById(member.getFamily().getId());
    }

    @Override
    public Family updateFamily(UUID familyId, Family familyDetails) {
        Family family = getFamilyById(familyId);
        family.setFamilyName(familyDetails.getFamilyName());
        family.setDescription(familyDetails.getDescription());
        return familyRepository.save(family);
    }

    @Override
    public void deleteFamily(UUID familyId) {
        Family family = getFamilyById(familyId);
        familyRepository.delete(family);
        // Also remove members of this family
        familyMemberRepository.deleteAll(familyMemberRepository.findByFamilyId(familyId));
    }

    @Override
    public String generateInviteCode(UUID familyId) {
        Family family = getFamilyById(familyId);
        String inviteCode = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        family.setInviteCode(inviteCode);
        familyRepository.save(family);
        return inviteCode;
    }
}
