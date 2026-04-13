package com.telemedicine.backend.dto;

import com.telemedicine.backend.enums.ConsultationStatus;
import com.telemedicine.backend.enums.ConsultationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsultationResponse {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private ConsultationType consultationType;
    private ConsultationStatus status;
    private LocalDateTime scheduledAt;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private String symptoms;
    private String diagnosis;
    private String notes;
    private LocalDateTime createdAt;
}
