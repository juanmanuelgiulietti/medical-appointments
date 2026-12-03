package com.juangiulietti.medicalappointments.patient.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdatePatientRequest (
        @NotBlank(message = "First name cannot be blank") @Size(max = 100, message = "First name length cannot be greater than 100")
        String firstName,

        @NotBlank(message = "Last name cannot be blank") @Size(max = 100, message = "Last name length cannot be greater than 100")
        String lastName,

        @Size(max = 30, message = "Phone number length cannot be greater than 30")
        String phoneNumber,

        @Size(max = 50, message = "Health insurance length cannot be greater than 50")
        String healthInsurance
){}
