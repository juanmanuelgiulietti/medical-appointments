package com.juangiulietti.medicalappointments.weeklyschedule.dto;

import jakarta.validation.constraints.NotNull;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record CreateWeeklyScheduleRequest (
        @NotNull(message = "Doctor id cannot be null")
        Long doctorId,

        @NotNull(message = "Location id cannot be null")
        Long locationId,

        @NotNull(message = "Day of week cannot be null")
        DayOfWeek dayOfWeek,

        @NotNull(message = "Start time cannot be null")
        LocalTime startTime,

        @NotNull(message = "End time cannot be null")
        LocalTime endTime
){}
