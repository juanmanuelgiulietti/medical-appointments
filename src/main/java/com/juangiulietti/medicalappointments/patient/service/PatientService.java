package com.juangiulietti.medicalappointments.patient.service;

import com.juangiulietti.medicalappointments.exception.DuplicateException;
import com.juangiulietti.medicalappointments.exception.NotFoundException;
import com.juangiulietti.medicalappointments.patient.dto.CreatePatientRequest;
import com.juangiulietti.medicalappointments.patient.dto.CreatePatientResponse;
import com.juangiulietti.medicalappointments.patient.dto.PatientResponse;
import com.juangiulietti.medicalappointments.patient.dto.UpdatePatientRequest;
import com.juangiulietti.medicalappointments.patient.entity.Patient;
import com.juangiulietti.medicalappointments.patient.mapper.PatientMapper;
import com.juangiulietti.medicalappointments.patient.repository.PatientRepository;
import com.juangiulietti.medicalappointments.user.entity.UserRole;
import com.juangiulietti.medicalappointments.user.result.CreatedUser;
import com.juangiulietti.medicalappointments.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class PatientService {
    private final PatientRepository repository;
    private final UserService userService;

    public PatientService(PatientRepository repository, UserService userService) {
        this.repository = repository;
        this.userService = userService;
    }

    @Transactional
    public CreatePatientResponse createPatient(CreatePatientRequest request) {
        String documentNumber = request.documentNumber().strip().toUpperCase(Locale.ROOT);

        if (repository.existsByDocumentNumber(documentNumber)) {
            throw new DuplicateException("Patient with document number: " + documentNumber + " already exists");
        }

        CreatedUser createdUser = userService.createUser(request.firstName(), request.lastName(), request.email(), request.phoneNumber(), UserRole.PATIENT);
        Patient patient = new Patient(documentNumber, createdUser.user(), request.healthInsurance());
        Patient saved = repository.save(patient);
        return PatientMapper.toResponse(saved, createdUser.initialPassword());
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> getAllPatients() {
        return repository.findAllByUserActiveTrue().stream()
                .map(PatientMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PatientResponse getPatientById(Long id){
        Patient patient = repository.findByIdAndUserActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Patient with id: " + id + " not found"));

        return PatientMapper.toResponse(patient);
    }

    @Transactional(readOnly = true)
    public PatientResponse getPatientByDocumentNumber(String documentNumber){
        String normalized = documentNumber.strip().toUpperCase(Locale.ROOT);
        Patient patient = repository.findByDocumentNumberAndUserActiveTrue(normalized)
                .orElseThrow(() -> new NotFoundException("Patient with document number: " + normalized + " not found"));

        return PatientMapper.toResponse(patient);
    }

    @Transactional
    public PatientResponse updatePatient(Long id, UpdatePatientRequest request){
        Patient patient = repository.findByIdAndUserActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Patient with id: " + id + " not found"));

        patient.getUser().update(request.firstName(), request.lastName(), request.phoneNumber());
        patient.update(request.healthInsurance());
        return PatientMapper.toResponse(patient);
    }

    @Transactional
    public void deactivatePatient(Long id){
        Patient patient = repository.findByIdAndUserActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Patient with id: " + id + " not found"));

        patient.getUser().deactivate();
    }
}
