package com.juangiulietti.medicalappointments.weeklyschedule.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record WeeklyScheduleResponse(
        Long id,
        Long doctorId,
        String doctorFirstName,
        String doctorLastName,
        Long locationId,
        String locationName,
        DayOfWeek dayOfWeek,
        LocalTime startTime,
        LocalTime endTime
){}