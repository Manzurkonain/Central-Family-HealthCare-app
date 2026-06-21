package com.manzur.dto;

import lombok.*;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmergencyContactDto {
    private UUID id;
    private UUID userId;
    private String name;
    private String relation;
    private String phoneNumber;
}
