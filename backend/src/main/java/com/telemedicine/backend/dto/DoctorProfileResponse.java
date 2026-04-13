package com.telemedicine.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorProfileResponse {
    private Long id;
    private Long userId;
    private String specialization;
    private String license;
    private String bio;
    private Double consultationFee;
    private Boolean isActive;
    private String yearsOfExperience;
    private LocalDateTime createdAt;
}
