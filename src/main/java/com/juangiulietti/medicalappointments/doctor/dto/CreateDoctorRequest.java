package com.juangiulietti.medicalappointments.doctor.dto;

import jakarta.validation.constraints.*;

import java.util.Set;

public record CreateDoctorRequest(
    @NotBlank(message = "First name cannot be blank") @Size(max = 100, message = "First name length cannot be greater than 100")
    String firstName,

    @NotBlank(message = "Last name cannot be blank") @Size(max = 100, message = "Last name length cannot be greater than 100")
    String lastName,

    @NotBlank(message = "Email cannot be blank") @Size(max = 255, message = "Email length cannot be greater than 255") @Email(message = "Email format is invalid")
    String email,

    @Size(max = 30, message = "Phone number length cannot be greater than 30")
    String phoneNumber,

    @NotBlank(message = "License number cannot be blank") @Size(max = 50, message = "License number length cannot be greater than 50")
    String licenseNumber,

    @NotEmpty(message = "Specialty ids cannot be empty")
    Set<@NotNull(message = "Specialty id cannot be null") Long> specialtyIds
){}
