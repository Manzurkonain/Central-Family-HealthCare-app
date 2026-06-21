package com.manzur.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileDto {
    private UUID id;
    private String fileName;
    private String fileType;
    private String fileUrl;
    private UUID uploadedBy;
    private LocalDateTime uploadedAt;
}
