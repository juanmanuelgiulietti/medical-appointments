package com.juangiulietti.medicalappointments.patient.repository;

import com.juangiulietti.medicalappointments.patient.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByDocumentNumber(String documentNumber);
    List<Patient> findAllByUserActiveTrue();
    Optional<Patient> findByIdAndUserActiveTrue(Long id);
    Optional<Patient> findByDocumentNumberAndUserActiveTrue(String documentNumber);
}
