package com.juangiulietti.medicalappointments.patient.dto;

public record CreatePatientResponse (
        Long id,
        String documentNumber,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String healthInsurance,
        String initialPassword
){}
