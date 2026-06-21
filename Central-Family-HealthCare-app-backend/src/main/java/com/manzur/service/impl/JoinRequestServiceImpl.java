package com.manzur.service.impl;

import com.manzur.entity.Family;
import com.manzur.entity.FamilyMember;
import com.manzur.entity.JoinRequest;
import com.manzur.entity.User;
import com.manzur.enums.Role;
import com.manzur.enums.Status;
import com.manzur.repository.FamilyMemberRepository;
import com.manzur.repository.FamilyRepository;
import com.manzur.repository.JoinRequestRepository;
import com.manzur.repository.UserRepository;
import com.manzur.service.JoinRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class JoinRequestServiceImpl implements JoinRequestService {

    private final JoinRequestRepository joinRequestRepository;
    private final FamilyMemberRepository familyMemberRepository;
    private final FamilyRepository familyRepository;
    private final UserRepository userRepository;

    @Override
    public JoinRequest createJoinRequest(UUID familyId, UUID userId) {
        Family family = familyRepository.findById(familyId)
                .orElseThrow(() -> new RuntimeException("Family not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (familyMemberRepository.findByFamilyIdAndUserId(family.getId(), user.getId()).isPresent()) {
            throw new IllegalArgumentException("User is already a member of this family");
        }

        JoinRequest request = JoinRequest.builder()
                .family(family)
                .user(user)
                .status(Status.PENDING)
                .build();

        return joinRequestRepository.save(request);
    }

    @Override
    public List<JoinRequest> getPendingRequests(UUID familyId) {
        return joinRequestRepository.findByFamilyIdAndStatus(familyId, Status.PENDING);
    }

    @Override
    public void approveRequest(UUID requestId) {
        JoinRequest request = joinRequestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Join request not found"));

        if (request.getStatus() != Status.PENDING) {
            throw new IllegalStateException("Request has already been processed");
        }

        request.setStatus(Status.APPROVED);
        joinRequestRepository.save(request);

        // Add user as MEMBER
        FamilyMember member = FamilyMember.builder()
                .family(request.getFamily())
                .user(request.getUser())
                .role(Role.MEMBER)
                .build();
        familyMemberRepository.save(member);
    }

    @Override
    public void rejectRequest(UUID requestId) {
        JoinRequest request = joinRequestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Join request not found"));

        if (request.getStatus() != Status.PENDING) {
            throw new IllegalStateException("Request has already been processed");
        }

        request.setStatus(Status.REJECTED);
        joinRequestRepository.save(request);
    }

    @Override
    public void leaveFamily(UUID familyId, UUID userId) {
        FamilyMember member = familyMemberRepository.findByFamilyIdAndUserId(familyId, userId)
                .orElseThrow(() -> new IllegalArgumentException("User is not a member of this family"));
        familyMemberRepository.delete(member);
    }
}
