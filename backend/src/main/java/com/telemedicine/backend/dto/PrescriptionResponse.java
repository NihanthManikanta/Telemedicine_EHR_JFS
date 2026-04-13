package com.telemedicine.backend.dto;

import com.telemedicine.backend.enums.PrescriptionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionResponse {
    private Long id;
    private Long consultationId;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    private PrescriptionStatus status;
    private String notes;
    private LocalDateTime createdAt;
}
