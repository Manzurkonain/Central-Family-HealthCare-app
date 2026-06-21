package com.manzur.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JoinRequestDto {
    public enum Status {
        PENDING,
        APPROVED,
        REJECTED
    }

    private UUID id;
    private UUID familyId;
    private UUID userId;
    private Status status;
    private LocalDateTime requestedAt;
}
