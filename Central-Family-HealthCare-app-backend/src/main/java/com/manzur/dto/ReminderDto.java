package com.manzur.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReminderDto {
    public enum Status {
        PENDING,
        TAKEN,
        SKIPPED
    }

    private UUID id;
    private UUID medicineId;
    private LocalTime time;
    private Status status;
    private LocalDateTime createdAt;
}
