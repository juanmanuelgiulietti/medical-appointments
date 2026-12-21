package com.juangiulietti.medicalappointments.scheduleexception.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateScheduleExceptionRequest(
        @NotBlank(message = "Reason cannot be blank") @Size(max = 500, message = "Reason length cannot be greater than 500")
        String reason
){}
