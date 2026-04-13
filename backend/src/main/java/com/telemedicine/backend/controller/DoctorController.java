package com.telemedicine.backend.controller;

import com.telemedicine.backend.dto.DoctorProfileRequest;
import com.telemedicine.backend.dto.DoctorProfileResponse;
import com.telemedicine.backend.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    
    private final DoctorService doctorService;
    
    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }
    
    @PostMapping
    public ResponseEntity<DoctorProfileResponse> createDoctorProfile(@RequestBody DoctorProfileRequest request) {
        try {
            DoctorProfileResponse response = doctorService.createDoctorProfile(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DoctorProfileResponse> getDoctorProfileById(@PathVariable Long id) {
        try {
            DoctorProfileResponse response = doctorService.getDoctorProfileById(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<DoctorProfileResponse>> getAllDoctors() {
        List<DoctorProfileResponse> doctors = doctorService.getAllDoctors();
        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }
    
    @GetMapping("/active/list")
    public ResponseEntity<List<DoctorProfileResponse>> getAllActiveDoctors() {
        List<DoctorProfileResponse> doctors = doctorService.getAllActiveDoctors();
        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DoctorProfileResponse> updateDoctorProfile(@PathVariable Long id,
                                                                     @RequestBody DoctorProfileRequest request) {
        try {
            DoctorProfileResponse response = doctorService.updateDoctorProfile(id, request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}/activate")
    public ResponseEntity<Void> activateDoctorProfile(@PathVariable Long id) {
        try {
            doctorService.activateDoctorProfile(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateDoctorProfile(@PathVariable Long id) {
        try {
            doctorService.deactivateDoctorProfile(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
