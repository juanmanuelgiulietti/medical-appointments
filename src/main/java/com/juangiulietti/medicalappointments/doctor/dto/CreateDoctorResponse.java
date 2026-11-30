package com.juangiulietti.medicalappointments.doctor.dto;

import com.juangiulietti.medicalappointments.specialty.dto.SpecialtyResponse;

import java.util.List;

public record CreateDoctorResponse(
        Long id,
        String licenseNumber,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String initialPassword,
        List<SpecialtyResponse> specialties
) {}
