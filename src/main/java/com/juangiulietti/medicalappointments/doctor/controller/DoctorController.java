package com.juangiulietti.medicalappointments.doctor.controller;

import com.juangiulietti.medicalappointments.doctor.dto.CreateDoctorRequest;
import com.juangiulietti.medicalappointments.doctor.dto.CreateDoctorResponse;
import com.juangiulietti.medicalappointments.doctor.dto.DoctorResponse;
import com.juangiulietti.medicalappointments.doctor.dto.UpdateDoctorRequest;
import com.juangiulietti.medicalappointments.doctor.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateDoctorResponse createDoctor(@RequestBody @Valid CreateDoctorRequest request) {
        return service.createDoctor(request);
    }

    @GetMapping
    public List<DoctorResponse> getAllDoctors() {
        return service.getAllDoctors();
    }

    @GetMapping("/{id}")
    public DoctorResponse getDoctorById(@PathVariable Long id){
        return service.getDoctorById(id);
    }

    @PutMapping("/{id}")
    public DoctorResponse updateDoctor(@PathVariable Long id, @RequestBody @Valid UpdateDoctorRequest request){
        return service.updateDoctor(id, request);
    }

    @PostMapping("/{doctorId}/specialties/{specialtyId}")
    public DoctorResponse addSpecialty(@PathVariable Long doctorId, @PathVariable Long specialtyId){
        return service.addSpecialty(doctorId, specialtyId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivateDoctor(@PathVariable Long id){
        service.deactivateDoctor(id);
    }

    @DeleteMapping("/{doctorId}/specialties/{specialtyId}")
    public DoctorResponse removeSpecialty(@PathVariable Long doctorId, @PathVariable Long specialtyId){
        return service.removeSpecialty(doctorId, specialtyId);
    }
}
