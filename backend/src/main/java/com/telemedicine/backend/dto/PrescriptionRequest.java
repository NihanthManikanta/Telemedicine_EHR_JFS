package com.telemedicine.backend.dto;

import com.telemedicine.backend.enums.PrescriptionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionRequest {
    private Long consultationId;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    private String notes;
}
