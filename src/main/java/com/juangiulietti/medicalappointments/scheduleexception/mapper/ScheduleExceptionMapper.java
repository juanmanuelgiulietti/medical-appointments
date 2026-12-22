package com.juangiulietti.medicalappointments.scheduleexception.mapper;

import com.juangiulietti.medicalappointments.scheduleexception.dto.ScheduleExceptionResponse;
import com.juangiulietti.medicalappointments.scheduleexception.entity.ScheduleException;

public class ScheduleExceptionMapper {
    private ScheduleExceptionMapper(){}

    public static ScheduleExceptionResponse toResponse(ScheduleException scheduleException) {
        return new ScheduleExceptionResponse(
                scheduleException.getId(),
                scheduleException.getScope(),
                scheduleException.getDoctor() == null ? null : scheduleException.getDoctor().getId(),
                scheduleException.getLocation() == null ? null : scheduleException.getLocation().getId(),
                scheduleException.getStartAt(),
                scheduleException.getEndAt(),
                scheduleException.getReason(),
                scheduleException.getCreatedBy().getId(),
                scheduleException.getCreatedAt()
        );
    }
}
