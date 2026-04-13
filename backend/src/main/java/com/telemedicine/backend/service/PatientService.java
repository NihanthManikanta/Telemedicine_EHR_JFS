package com.telemedicine.backend.service;

import com.telemedicine.backend.dto.PatientProfileRequest;
import com.telemedicine.backend.dto.PatientProfileResponse;
import com.telemedicine.backend.entity.PatientProfile;
import com.telemedicine.backend.entity.User;
import com.telemedicine.backend.repository.PatientProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {
    
    private final PatientProfileRepository patientProfileRepository;
    private final UserService userService;
    
    public PatientService(PatientProfileRepository patientProfileRepository, UserService userService) {
        this.patientProfileRepository = patientProfileRepository;
        this.userService = userService;
    }
    
    public PatientProfileResponse createPatientProfile(PatientProfileRequest request) {
        User user = userService.getUserEntityById(request.getUserId());
        
        PatientProfile patientProfile = new PatientProfile();
        patientProfile.setUser(user);
        patientProfile.setDateOfBirth(request.getDateOfBirth());
        patientProfile.setGender(request.getGender());
        patientProfile.setAddress(request.getAddress());
        patientProfile.setCity(request.getCity());
        patientProfile.setState(request.getState());
        patientProfile.setZipCode(request.getZipCode());
        patientProfile.setBloodGroup(request.getBloodGroup());
        patientProfile.setMedicalHistory(request.getMedicalHistory());
        
        PatientProfile savedProfile = patientProfileRepository.save(patientProfile);
        return mapToPatientProfileResponse(savedProfile);
    }
    
    public PatientProfileResponse getPatientProfileById(Long patientId) {
        PatientProfile patientProfile = patientProfileRepository.findById(patientId)
            .orElseThrow(() -> new IllegalArgumentException("Patient profile not found with ID: " + patientId));
        return mapToPatientProfileResponse(patientProfile);
    }
    
    public List<PatientProfileResponse> getAllPatients() {
        return patientProfileRepository.findAll().stream()
            .map(this::mapToPatientProfileResponse)
            .collect(Collectors.toList());
    }
    
    public PatientProfileResponse updatePatientProfile(Long patientId, PatientProfileRequest request) {
        PatientProfile patientProfile = patientProfileRepository.findById(patientId)
            .orElseThrow(() -> new IllegalArgumentException("Patient profile not found with ID: " + patientId));
        
        if (request.getDateOfBirth() != null) patientProfile.setDateOfBirth(request.getDateOfBirth());
        if (request.getGender() != null) patientProfile.setGender(request.getGender());
        if (request.getAddress() != null) patientProfile.setAddress(request.getAddress());
        if (request.getCity() != null) patientProfile.setCity(request.getCity());
        if (request.getState() != null) patientProfile.setState(request.getState());
        if (request.getZipCode() != null) patientProfile.setZipCode(request.getZipCode());
        if (request.getBloodGroup() != null) patientProfile.setBloodGroup(request.getBloodGroup());
        if (request.getMedicalHistory() != null) patientProfile.setMedicalHistory(request.getMedicalHistory());
        
        PatientProfile updatedProfile = patientProfileRepository.save(patientProfile);
        return mapToPatientProfileResponse(updatedProfile);
    }
    
    public PatientProfile getPatientProfileEntityById(Long patientId) {
        return patientProfileRepository.findById(patientId)
            .orElseThrow(() -> new IllegalArgumentException("Patient profile not found with ID: " + patientId));
    }
    
    private PatientProfileResponse mapToPatientProfileResponse(PatientProfile profile) {
        return new PatientProfileResponse(
            profile.getId(),
            profile.getUser().getId(),
            profile.getDateOfBirth(),
            profile.getGender(),
            profile.getAddress(),
            profile.getCity(),
            profile.getState(),
            profile.getZipCode(),
            profile.getBloodGroup(),
            profile.getMedicalHistory(),
            profile.getCreatedAt()
        );
    }
}
