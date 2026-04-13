package com.telemedicine.backend.repository;

import com.telemedicine.backend.entity.Consultation;
import com.telemedicine.backend.enums.ConsultationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findByPatientProfileId(Long patientId);
    List<Consultation> findByDoctorProfileId(Long doctorId);
    List<Consultation> findByStatus(ConsultationStatus status);
}
