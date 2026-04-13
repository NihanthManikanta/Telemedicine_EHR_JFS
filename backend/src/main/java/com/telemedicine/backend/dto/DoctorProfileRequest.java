package com.telemedicine.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorProfileRequest {
    private Long userId;
    private String specialization;
    private String license;
    private String bio;
    private Double consultationFee;
    private String yearsOfExperience;
}
