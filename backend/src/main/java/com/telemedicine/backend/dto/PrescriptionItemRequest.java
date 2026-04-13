package com.telemedicine.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionItemRequest {
    private String medicationName;
    private String dosage;
    private String frequency;
    private Integer duration;
    private String instructions;
}
