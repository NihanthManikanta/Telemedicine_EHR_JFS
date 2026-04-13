package com.telemedicine.backend.service;

import com.telemedicine.backend.dto.DoctorProfileRequest;
import com.telemedicine.backend.dto.DoctorProfileResponse;
import com.telemedicine.backend.entity.DoctorProfile;
import com.telemedicine.backend.entity.User;
import com.telemedicine.backend.repository.DoctorProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {
    
    private final DoctorProfileRepository doctorProfileRepository;
    private final UserService userService;
    
    public DoctorService(DoctorProfileRepository doctorProfileRepository, UserService userService) {
        this.doctorProfileRepository = doctorProfileRepository;
        this.userService = userService;
    }
    
    public DoctorProfileResponse createDoctorProfile(DoctorProfileRequest request) {
        User user = userService.getUserEntityById(request.getUserId());
        
        DoctorProfile doctorProfile = new DoctorProfile();
        doctorProfile.setUser(user);
        doctorProfile.setSpecialization(request.getSpecialization());
        doctorProfile.setLicense(request.getLicense());
        doctorProfile.setBio(request.getBio());
        doctorProfile.setConsultationFee(request.getConsultationFee());
        doctorProfile.setYearsOfExperience(request.getYearsOfExperience());
        doctorProfile.setIsActive(true);
        
        DoctorProfile savedProfile = doctorProfileRepository.save(doctorProfile);
        return mapToDoctorProfileResponse(savedProfile);
    }
    
    public DoctorProfileResponse getDoctorProfileById(Long doctorId) {
        DoctorProfile doctorProfile = doctorProfileRepository.findById(doctorId)
            .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found with ID: " + doctorId));
        return mapToDoctorProfileResponse(doctorProfile);
    }
    
    public List<DoctorProfileResponse> getAllActiveDoctors() {
        return doctorProfileRepository.findByIsActiveTrue().stream()
            .map(this::mapToDoctorProfileResponse)
            .collect(Collectors.toList());
    }
    
    public List<DoctorProfileResponse> getAllDoctors() {
        return doctorProfileRepository.findAll().stream()
            .map(this::mapToDoctorProfileResponse)
            .collect(Collectors.toList());
    }
    
    public DoctorProfileResponse updateDoctorProfile(Long doctorId, DoctorProfileRequest request) {
        DoctorProfile doctorProfile = doctorProfileRepository.findById(doctorId)
            .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found with ID: " + doctorId));
        
        if (request.getSpecialization() != null) doctorProfile.setSpecialization(request.getSpecialization());
        if (request.getLicense() != null) doctorProfile.setLicense(request.getLicense());
        if (request.getBio() != null) doctorProfile.setBio(request.getBio());
        if (request.getConsultationFee() != null) doctorProfile.setConsultationFee(request.getConsultationFee());
        if (request.getYearsOfExperience() != null) doctorProfile.setYearsOfExperience(request.getYearsOfExperience());
        
        DoctorProfile updatedProfile = doctorProfileRepository.save(doctorProfile);
        return mapToDoctorProfileResponse(updatedProfile);
    }
    
    public void activateDoctorProfile(Long doctorId) {
        DoctorProfile doctorProfile = doctorProfileRepository.findById(doctorId)
            .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found with ID: " + doctorId));
        doctorProfile.setIsActive(true);
        doctorProfileRepository.save(doctorProfile);
    }
    
    public void deactivateDoctorProfile(Long doctorId) {
        DoctorProfile doctorProfile = doctorProfileRepository.findById(doctorId)
            .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found with ID: " + doctorId));
        doctorProfile.setIsActive(false);
        doctorProfileRepository.save(doctorProfile);
    }
    
    public DoctorProfile getDoctorProfileEntityById(Long doctorId) {
        return doctorProfileRepository.findById(doctorId)
            .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found with ID: " + doctorId));
    }
    
    private DoctorProfileResponse mapToDoctorProfileResponse(DoctorProfile profile) {
        return new DoctorProfileResponse(
            profile.getId(),
            profile.getUser().getId(),
            profile.getSpecialization(),
            profile.getLicense(),
            profile.getBio(),
            profile.getConsultationFee(),
            profile.getIsActive(),
            profile.getYearsOfExperience(),
            profile.getCreatedAt()
        );
    }
}
