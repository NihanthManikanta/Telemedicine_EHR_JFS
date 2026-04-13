package com.telemedicine.backend.service;

import com.telemedicine.backend.dto.ConsultationBookRequest;
import com.telemedicine.backend.dto.ConsultationResponse;
import com.telemedicine.backend.entity.Consultation;
import com.telemedicine.backend.entity.ConsultationActivityLog;
import com.telemedicine.backend.entity.DoctorProfile;
import com.telemedicine.backend.entity.PatientProfile;
import com.telemedicine.backend.enums.ConsultationStatus;
import com.telemedicine.backend.repository.ConsultationActivityLogRepository;
import com.telemedicine.backend.repository.ConsultationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultationService {
    
    private final ConsultationRepository consultationRepository;
    private final ConsultationActivityLogRepository activityLogRepository;
    private final PatientService patientService;
    private final DoctorService doctorService;
    
    public ConsultationService(ConsultationRepository consultationRepository,
                              ConsultationActivityLogRepository activityLogRepository,
                              PatientService patientService,
                              DoctorService doctorService) {
        this.consultationRepository = consultationRepository;
        this.activityLogRepository = activityLogRepository;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }
    
    public ConsultationResponse bookConsultation(ConsultationBookRequest request) {
        PatientProfile patientProfile = patientService.getPatientProfileEntityById(request.getPatientId());
        DoctorProfile doctorProfile = doctorService.getDoctorProfileEntityById(request.getDoctorId());
        
        Consultation consultation = new Consultation();
        consultation.setPatientProfile(patientProfile);
        consultation.setDoctorProfile(doctorProfile);
        consultation.setConsultationType(request.getConsultationType());
        consultation.setStatus(ConsultationStatus.SCHEDULED);
        consultation.setScheduledAt(request.getScheduledAt());
        consultation.setSymptoms(request.getSymptoms());
        
        Consultation savedConsultation = consultationRepository.save(consultation);
        logConsultationActivity(savedConsultation, "CONSULTATION_BOOKED", "Consultation scheduled");
        
        return mapToConsultationResponse(savedConsultation);
    }
    
    public ConsultationResponse getConsultationById(Long consultationId) {
        Consultation consultation = consultationRepository.findById(consultationId)
            .orElseThrow(() -> new IllegalArgumentException("Consultation not found with ID: " + consultationId));
        return mapToConsultationResponse(consultation);
    }
    
    public List<ConsultationResponse> getPatientConsultations(Long patientId) {
        return consultationRepository.findByPatientProfileId(patientId).stream()
            .map(this::mapToConsultationResponse)
            .collect(Collectors.toList());
    }
    
    public List<ConsultationResponse> getDoctorConsultations(Long doctorId) {
        return consultationRepository.findByDoctorProfileId(doctorId).stream()
            .map(this::mapToConsultationResponse)
            .collect(Collectors.toList());
    }
    
    public ConsultationResponse startConsultation(Long consultationId) {
        Consultation consultation = consultationRepository.findById(consultationId)
            .orElseThrow(() -> new IllegalArgumentException("Consultation not found with ID: " + consultationId));
        
        if (!consultation.getStatus().equals(ConsultationStatus.SCHEDULED)) {
            throw new IllegalArgumentException("Only scheduled consultations can be started");
        }
        
        consultation.setStatus(ConsultationStatus.IN_PROGRESS);
        consultation.setStartedAt(LocalDateTime.now());
        
        Consultation updatedConsultation = consultationRepository.save(consultation);
        logConsultationActivity(updatedConsultation, "CONSULTATION_STARTED", "Consultation started");
        
        return mapToConsultationResponse(updatedConsultation);
    }
    
    public ConsultationResponse completeConsultation(Long consultationId, String diagnosis, String notes) {
        Consultation consultation = consultationRepository.findById(consultationId)
            .orElseThrow(() -> new IllegalArgumentException("Consultation not found with ID: " + consultationId));
        
        if (!consultation.getStatus().equals(ConsultationStatus.IN_PROGRESS)) {
            throw new IllegalArgumentException("Only in-progress consultations can be completed");
        }
        
        consultation.setStatus(ConsultationStatus.COMPLETED);
        consultation.setEndedAt(LocalDateTime.now());
        consultation.setDiagnosis(diagnosis);
        consultation.setNotes(notes);
        
        Consultation updatedConsultation = consultationRepository.save(consultation);
        logConsultationActivity(updatedConsultation, "CONSULTATION_COMPLETED", "Consultation completed");
        
        return mapToConsultationResponse(updatedConsultation);
    }
    
    public ConsultationResponse cancelConsultation(Long consultationId) {
        Consultation consultation = consultationRepository.findById(consultationId)
            .orElseThrow(() -> new IllegalArgumentException("Consultation not found with ID: " + consultationId));
        
        consultation.setStatus(ConsultationStatus.CANCELLED);
        
        Consultation updatedConsultation = consultationRepository.save(consultation);
        logConsultationActivity(updatedConsultation, "CONSULTATION_CANCELLED", "Consultation cancelled");
        
        return mapToConsultationResponse(updatedConsultation);
    }
    
    public Consultation getConsultationEntityById(Long consultationId) {
        return consultationRepository.findById(consultationId)
            .orElseThrow(() -> new IllegalArgumentException("Consultation not found with ID: " + consultationId));
    }
    
    private void logConsultationActivity(Consultation consultation, String activity, String details) {
        ConsultationActivityLog log = new ConsultationActivityLog();
        log.setConsultation(consultation);
        log.setUser(consultation.getDoctorProfile().getUser());
        log.setActivity(activity);
        log.setDetails(details);
        log.setActivityTime(LocalDateTime.now());
        activityLogRepository.save(log);
    }
    
    private ConsultationResponse mapToConsultationResponse(Consultation consultation) {
        return new ConsultationResponse(
            consultation.getId(),
            consultation.getPatientProfile().getId(),
            consultation.getDoctorProfile().getId(),
            consultation.getConsultationType(),
            consultation.getStatus(),
            consultation.getScheduledAt(),
            consultation.getStartedAt(),
            consultation.getEndedAt(),
            consultation.getSymptoms(),
            consultation.getDiagnosis(),
            consultation.getNotes(),
            consultation.getCreatedAt()
        );
    }
}
