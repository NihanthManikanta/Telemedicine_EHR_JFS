package com.telemedicine.backend.dto;

import com.telemedicine.backend.enums.ConsultationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsultationBookRequest {
    private Long patientId;
    private Long doctorId;
    private ConsultationType consultationType;
    private LocalDateTime scheduledAt;
    private String symptoms;
}
