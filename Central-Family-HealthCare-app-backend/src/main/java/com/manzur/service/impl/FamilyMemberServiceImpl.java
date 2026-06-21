package com.manzur.service.impl;

import com.manzur.entity.FamilyMember;
import com.manzur.enums.Role;
import com.manzur.repository.FamilyMemberRepository;
import com.manzur.service.FamilyMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FamilyMemberServiceImpl implements FamilyMemberService {

    private final FamilyMemberRepository familyMemberRepository;

    @Override
    public List<FamilyMember> getAllMembers(UUID familyId) {
        return familyMemberRepository.findByFamilyId(familyId);
    }

    @Override
    public FamilyMember getMemberById(UUID memberId) {
        return familyMemberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Family member not found with id: " + memberId));
    }

    @Override
    public void removeMember(UUID memberId) {
        FamilyMember member = getMemberById(memberId);
        familyMemberRepository.delete(member);
    }

    @Override
    public FamilyMember updateMemberRole(UUID memberId, Role role) {
        FamilyMember member = getMemberById(memberId);
        member.setRole(role);
        return familyMemberRepository.save(member);
    }
}
