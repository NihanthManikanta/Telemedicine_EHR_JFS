package com.telemedicine.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecordResponse {
    private Long id;
    private Long patientId;
    private String recordType;
    private String description;
    private String diagnosis;
    private String treatment;
    private String attachmentUrl;
    private LocalDateTime recordDate;
    private LocalDateTime createdAt;
}
