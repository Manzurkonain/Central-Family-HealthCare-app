package com.manzur.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecordDto {
    private UUID id;
    private UUID userId;
    private String title;
    private String description;
    private String recordType;
    private String fileUrl;
    private LocalDateTime uploadedAt;
}
