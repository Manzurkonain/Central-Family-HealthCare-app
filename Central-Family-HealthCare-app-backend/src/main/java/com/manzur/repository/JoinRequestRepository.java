package com.manzur.repository;

import com.manzur.entity.JoinRequest;
import com.manzur.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface JoinRequestRepository extends JpaRepository<JoinRequest, UUID> {
    List<JoinRequest> findByFamilyIdAndStatus(UUID familyId, Status status);
    List<JoinRequest> findByUserId(UUID userId);
}
