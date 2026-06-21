package com.manzur.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionDto {
    private UUID id;
    private UUID userId;
    private String doctorName;
    private String hospitalName;
    private String notes;
    private String fileUrl;
    private LocalDateTime createdAt;
}
