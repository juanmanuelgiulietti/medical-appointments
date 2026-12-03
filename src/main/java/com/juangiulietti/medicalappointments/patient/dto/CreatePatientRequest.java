package com.juangiulietti.medicalappointments.patient.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreatePatientRequest (
        @NotBlank(message = "Document number cannot be blank") @Size(max = 30, message = "Document number length cannot be greater than 30")
        String documentNumber,

        @NotBlank(message = "First name cannot be blank") @Size(max = 100, message = "First name length cannot be greater than 100")
        String firstName,

        @NotBlank(message = "Last name cannot be blank") @Size(max = 100, message = "Last name length cannot be greater than 100")
        String lastName,

        @NotBlank(message = "Email cannot be blank") @Size(max = 255, message = "Email length cannot be greater than 255") @Email(message = "Email format is invalid")
        String email,

        @Size(max = 30, message = "Phone number length cannot be greater than 30")
        String phoneNumber,

        @Size(max = 50, message = "Health insurance length cannot be greater than 50")
        String healthInsurance
){}
