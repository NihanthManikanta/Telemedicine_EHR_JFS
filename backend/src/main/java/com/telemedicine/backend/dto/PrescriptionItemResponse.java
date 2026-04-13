package com.telemedicine.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionItemResponse {
    private Long id;
    private String medicationName;
    private String dosage;
    private String frequency;
    private Integer duration;
    private String instructions;
    private LocalDateTime createdAt;
}
