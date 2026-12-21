package com.juangiulietti.medicalappointments.scheduleexception.dto;

import com.juangiulietti.medicalappointments.scheduleexception.entity.Scope;

import java.time.Instant;
import java.time.LocalDateTime;

public record ScheduleExceptionResponse(
        Long id,
        Scope scope,
        Long doctorId,
        Long locationId,
        LocalDateTime startAt,
        LocalDateTime endAt,
        String reason,
        Long createdById,
        Instant createdAt
){}
