package com.telemedicine.backend.controller;

import com.telemedicine.backend.dto.PrescriptionItemRequest;
import com.telemedicine.backend.dto.PrescriptionItemResponse;
import com.telemedicine.backend.dto.PrescriptionRequest;
import com.telemedicine.backend.dto.PrescriptionResponse;
import com.telemedicine.backend.service.PrescriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {
    
    private final PrescriptionService prescriptionService;
    
    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }
    
    @PostMapping
    public ResponseEntity<PrescriptionResponse> createPrescription(@RequestBody PrescriptionRequest request) {
        try {
            PrescriptionResponse response = prescriptionService.createPrescription(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionResponse> getPrescriptionById(@PathVariable Long id) {
        try {
            PrescriptionResponse response = prescriptionService.getPrescriptionById(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/consultation/{consultationId}")
    public ResponseEntity<PrescriptionResponse> getPrescriptionByConsultationId(@PathVariable Long consultationId) {
        try {
            PrescriptionResponse response = prescriptionService.getPrescriptionByConsultationId(consultationId);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<PrescriptionResponse>> getAllPrescriptions() {
        List<PrescriptionResponse> prescriptions = prescriptionService.getAllPrescriptions();
        return new ResponseEntity<>(prescriptions, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PrescriptionResponse> updatePrescription(@PathVariable Long id,
                                                                   @RequestBody PrescriptionRequest request) {
        try {
            PrescriptionResponse response = prescriptionService.updatePrescription(id, request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}/dispense")
    public ResponseEntity<Void> dispensePrescription(@PathVariable Long id) {
        try {
            prescriptionService.dispensePrescription(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}/expire")
    public ResponseEntity<Void> expirePrescription(@PathVariable Long id) {
        try {
            prescriptionService.expirePrescription(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelPrescription(@PathVariable Long id) {
        try {
            prescriptionService.cancelPrescription(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PostMapping("/{prescriptionId}/items")
    public ResponseEntity<PrescriptionItemResponse> addPrescriptionItem(@PathVariable Long prescriptionId,
                                                                       @RequestBody PrescriptionItemRequest request) {
        try {
            PrescriptionItemResponse response = prescriptionService.addPrescriptionItem(prescriptionId, request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/{prescriptionId}/items")
    public ResponseEntity<List<PrescriptionItemResponse>> getPrescriptionItems(@PathVariable Long prescriptionId) {
        List<PrescriptionItemResponse> items = prescriptionService.getPrescriptionItems(prescriptionId);
        return new ResponseEntity<>(items, HttpStatus.OK);
    }
}
