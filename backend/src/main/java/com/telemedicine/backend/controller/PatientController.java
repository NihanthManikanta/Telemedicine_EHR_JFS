package com.telemedicine.backend.controller;

import com.telemedicine.backend.dto.PatientProfileRequest;
import com.telemedicine.backend.dto.PatientProfileResponse;
import com.telemedicine.backend.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    
    private final PatientService patientService;
    
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }
    
    @PostMapping
    public ResponseEntity<PatientProfileResponse> createPatientProfile(@RequestBody PatientProfileRequest request) {
        try {
            PatientProfileResponse response = patientService.createPatientProfile(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PatientProfileResponse> getPatientProfileById(@PathVariable Long id) {
        try {
            PatientProfileResponse response = patientService.getPatientProfileById(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<PatientProfileResponse>> getAllPatients() {
        List<PatientProfileResponse> patients = patientService.getAllPatients();
        return new ResponseEntity<>(patients, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PatientProfileResponse> updatePatientProfile(@PathVariable Long id,
                                                                       @RequestBody PatientProfileRequest request) {
        try {
            PatientProfileResponse response = patientService.updatePatientProfile(id, request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
