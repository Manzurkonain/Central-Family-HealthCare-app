package com.manzur.dto;

import com.manzur.enums.Role;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FamilyMemberDto {


    private UUID id;
    private UUID familyId;
    private UUID userId;
    private Role role;
    private LocalDateTime joinedAt;
}
