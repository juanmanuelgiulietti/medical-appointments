package com.juangiulietti.medicalappointments.patient.dto;

public record PatientResponse (
        Long id,
        String documentNumber,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String healthInsurance
){}
