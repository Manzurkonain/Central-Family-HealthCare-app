package com.manzur.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentDto {
    private UUID id;
    private UUID userId;
    private String doctorName;
    private String hospitalName;
    private LocalDateTime appointmentDate;
    private String status;
}
