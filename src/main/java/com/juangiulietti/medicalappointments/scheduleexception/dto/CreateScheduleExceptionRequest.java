package com.juangiulietti.medicalappointments.scheduleexception.dto;

import com.juangiulietti.medicalappointments.scheduleexception.entity.Scope;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CreateScheduleExceptionRequest(
        @NotNull(message = "Scope cannot be null")
        Scope scope,

        Long doctorId,

        Long locationId,

        @NotNull(message = "Start date cannot be null")
        LocalDateTime startAt,

        @NotNull(message = "End date cannot be null")
        LocalDateTime endAt,

        @NotNull(message = "Created by id cannot be null")
        Long createdById,

        @NotBlank(message = "Reason cannot be blank") @Size(max = 500, message = "Reason length cannot be greater than 500")
        String reason
){}
