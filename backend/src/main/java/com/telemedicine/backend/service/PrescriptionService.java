package com.telemedicine.backend.service;

import com.telemedicine.backend.dto.PrescriptionItemRequest;
import com.telemedicine.backend.dto.PrescriptionItemResponse;
import com.telemedicine.backend.dto.PrescriptionRequest;
import com.telemedicine.backend.dto.PrescriptionResponse;
import com.telemedicine.backend.entity.Consultation;
import com.telemedicine.backend.entity.Prescription;
import com.telemedicine.backend.entity.PrescriptionItem;
import com.telemedicine.backend.enums.PrescriptionStatus;
import com.telemedicine.backend.repository.PrescriptionItemRepository;
import com.telemedicine.backend.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PrescriptionService {
    
    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionItemRepository prescriptionItemRepository;
    private final ConsultationService consultationService;
    
    public PrescriptionService(PrescriptionRepository prescriptionRepository,
                              PrescriptionItemRepository prescriptionItemRepository,
                              ConsultationService consultationService) {
        this.prescriptionRepository = prescriptionRepository;
        this.prescriptionItemRepository = prescriptionItemRepository;
        this.consultationService = consultationService;
    }
    
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {
        Consultation consultation = consultationService.getConsultationEntityById(request.getConsultationId());
        
        Prescription prescription = new Prescription();
        prescription.setConsultation(consultation);
        prescription.setIssuedDate(request.getIssuedDate());
        prescription.setExpiryDate(request.getExpiryDate());
        prescription.setStatus(PrescriptionStatus.ACTIVE);
        prescription.setNotes(request.getNotes());
        
        Prescription savedPrescription = prescriptionRepository.save(prescription);
        return mapToPrescriptionResponse(savedPrescription);
    }
    
    public PrescriptionResponse getPrescriptionById(Long prescriptionId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new IllegalArgumentException("Prescription not found with ID: " + prescriptionId));
        return mapToPrescriptionResponse(prescription);
    }
    
    public PrescriptionResponse getPrescriptionByConsultationId(Long consultationId) {
        Prescription prescription = prescriptionRepository.findByConsultationId(consultationId)
            .orElseThrow(() -> new IllegalArgumentException("Prescription not found for consultation ID: " + consultationId));
        return mapToPrescriptionResponse(prescription);
    }
    
    public List<PrescriptionResponse> getAllPrescriptions() {
        return prescriptionRepository.findAll().stream()
            .map(this::mapToPrescriptionResponse)
            .collect(Collectors.toList());
    }
    
    public PrescriptionResponse updatePrescription(Long prescriptionId, PrescriptionRequest request) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new IllegalArgumentException("Prescription not found with ID: " + prescriptionId));
        
        if (request.getIssuedDate() != null) prescription.setIssuedDate(request.getIssuedDate());
        if (request.getExpiryDate() != null) prescription.setExpiryDate(request.getExpiryDate());
        if (request.getNotes() != null) prescription.setNotes(request.getNotes());
        
        Prescription updatedPrescription = prescriptionRepository.save(prescription);
        return mapToPrescriptionResponse(updatedPrescription);
    }
    
    public void dispensePrescription(Long prescriptionId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new IllegalArgumentException("Prescription not found with ID: " + prescriptionId));
        prescription.setStatus(PrescriptionStatus.DISPENSED);
        prescriptionRepository.save(prescription);
    }
    
    public void expirePrescription(Long prescriptionId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new IllegalArgumentException("Prescription not found with ID: " + prescriptionId));
        prescription.setStatus(PrescriptionStatus.EXPIRED);
        prescriptionRepository.save(prescription);
    }
    
    public void cancelPrescription(Long prescriptionId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new IllegalArgumentException("Prescription not found with ID: " + prescriptionId));
        prescription.setStatus(PrescriptionStatus.CANCELLED);
        prescriptionRepository.save(prescription);
    }
    
    public PrescriptionItemResponse addPrescriptionItem(Long prescriptionId, PrescriptionItemRequest request) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new IllegalArgumentException("Prescription not found with ID: " + prescriptionId));
        
        PrescriptionItem item = new PrescriptionItem();
        item.setPrescription(prescription);
        item.setMedicationName(request.getMedicationName());
        item.setDosage(request.getDosage());
        item.setFrequency(request.getFrequency());
        item.setDuration(request.getDuration());
        item.setInstructions(request.getInstructions());
        
        PrescriptionItem savedItem = prescriptionItemRepository.save(item);
        return mapToPrescriptionItemResponse(savedItem);
    }
    
    public List<PrescriptionItemResponse> getPrescriptionItems(Long prescriptionId) {
        return prescriptionItemRepository.findByPrescriptionId(prescriptionId).stream()
            .map(this::mapToPrescriptionItemResponse)
            .collect(Collectors.toList());
    }
    
    private PrescriptionResponse mapToPrescriptionResponse(Prescription prescription) {
        return new PrescriptionResponse(
            prescription.getId(),
            prescription.getConsultation().getId(),
            prescription.getIssuedDate(),
            prescription.getExpiryDate(),
            prescription.getStatus(),
            prescription.getNotes(),
            prescription.getCreatedAt()
        );
    }
    
    private PrescriptionItemResponse mapToPrescriptionItemResponse(PrescriptionItem item) {
        return new PrescriptionItemResponse(
            item.getId(),
            item.getMedicationName(),
            item.getDosage(),
            item.getFrequency(),
            item.getDuration(),
            item.getInstructions(),
            item.getCreatedAt()
        );
    }
}
