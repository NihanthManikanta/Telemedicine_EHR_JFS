package com.telemedicine.backend.controller;

import com.telemedicine.backend.dto.ConsultationBookRequest;
import com.telemedicine.backend.dto.ConsultationResponse;
import com.telemedicine.backend.service.ConsultationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultations")
public class ConsultationController {
    
    private final ConsultationService consultationService;
    
    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }
    
    @PostMapping("/book")
    public ResponseEntity<ConsultationResponse> bookConsultation(@RequestBody ConsultationBookRequest request) {
        try {
            ConsultationResponse response = consultationService.bookConsultation(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ConsultationResponse> getConsultationById(@PathVariable Long id) {
        try {
            ConsultationResponse response = consultationService.getConsultationById(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<ConsultationResponse>> getPatientConsultations(@PathVariable Long patientId) {
        List<ConsultationResponse> consultations = consultationService.getPatientConsultations(patientId);
        return new ResponseEntity<>(consultations, HttpStatus.OK);
    }
    
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<ConsultationResponse>> getDoctorConsultations(@PathVariable Long doctorId) {
        List<ConsultationResponse> consultations = consultationService.getDoctorConsultations(doctorId);
        return new ResponseEntity<>(consultations, HttpStatus.OK);
    }
    
    @PutMapping("/start/{id}")
    public ResponseEntity<ConsultationResponse> startConsultation(@PathVariable Long id) {
        try {
            ConsultationResponse response = consultationService.startConsultation(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @PutMapping("/complete/{id}")
    public ResponseEntity<ConsultationResponse> completeConsultation(@PathVariable Long id,
                                                                    @RequestParam(required = false) String diagnosis,
                                                                    @RequestParam(required = false) String notes) {
        try {
            ConsultationResponse response = consultationService.completeConsultation(id, diagnosis, notes);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @PutMapping("/cancel/{id}")
    public ResponseEntity<ConsultationResponse> cancelConsultation(@PathVariable Long id) {
        try {
            ConsultationResponse response = consultationService.cancelConsultation(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
