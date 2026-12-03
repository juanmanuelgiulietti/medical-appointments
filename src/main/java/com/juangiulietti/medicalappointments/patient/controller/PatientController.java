package com.juangiulietti.medicalappointments.patient.controller;

import com.juangiulietti.medicalappointments.patient.dto.CreatePatientRequest;
import com.juangiulietti.medicalappointments.patient.dto.CreatePatientResponse;
import com.juangiulietti.medicalappointments.patient.dto.PatientResponse;
import com.juangiulietti.medicalappointments.patient.dto.UpdatePatientRequest;
import com.juangiulietti.medicalappointments.patient.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatePatientResponse createPatient(@RequestBody @Valid CreatePatientRequest request) {
        return service.createPatient(request);
    }

    @GetMapping
    public List<PatientResponse> getAllPatients() {
        return service.getAllPatients();
    }

    @GetMapping("/{id}")
    public PatientResponse getPatientById(@PathVariable Long id){
        return service.getPatientById(id);
    }

    @GetMapping("/search")
    public PatientResponse getPatientByDocumentNumber(@RequestParam String documentNumber){
        return service.getPatientByDocumentNumber(documentNumber);
    }

    @PutMapping("/{id}")
    public PatientResponse updatePatient(@PathVariable Long id, @RequestBody @Valid UpdatePatientRequest request){
        return service.updatePatient(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivatePatient(@PathVariable Long id){
        service.deactivatePatient(id);
    }
}
