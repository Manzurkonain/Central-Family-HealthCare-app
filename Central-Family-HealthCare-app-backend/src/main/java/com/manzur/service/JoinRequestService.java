package com.manzur.service;

import com.manzur.entity.JoinRequest;
import java.util.List;
import java.util.UUID;

public interface JoinRequestService {
    JoinRequest createJoinRequest(UUID familyId, UUID userId);
    List<JoinRequest> getPendingRequests(UUID familyId);
    void approveRequest(UUID requestId);
    void rejectRequest(UUID requestId);
    void leaveFamily(UUID familyId, UUID userId);
}
