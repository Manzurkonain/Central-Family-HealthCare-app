package com.manzur.service;

import com.manzur.entity.FamilyMember;
import com.manzur.enums.Role;

import java.util.List;
import java.util.UUID;

public interface FamilyMemberService {
    List<FamilyMember> getAllMembers(UUID familyId);
    FamilyMember getMemberById(UUID memberId);
    void removeMember(UUID memberId);
    FamilyMember updateMemberRole(UUID memberId, Role role);
}
