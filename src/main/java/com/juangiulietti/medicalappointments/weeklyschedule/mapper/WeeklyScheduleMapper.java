package com.juangiulietti.medicalappointments.weeklyschedule.mapper;

import com.juangiulietti.medicalappointments.weeklyschedule.dto.WeeklyScheduleResponse;
import com.juangiulietti.medicalappointments.weeklyschedule.entity.WeeklySchedule;

public class WeeklyScheduleMapper {
    private WeeklyScheduleMapper(){}

    public static WeeklyScheduleResponse toResponse(WeeklySchedule weeklySchedule){
        return new WeeklyScheduleResponse(
                weeklySchedule.getId(),
                weeklySchedule.getDoctor().getId(),
                weeklySchedule.getDoctor().getUser().getFirstName(),
                weeklySchedule.getDoctor().getUser().getLastName(),
                weeklySchedule.getLocation().getId(),
                weeklySchedule.getLocation().getName(),
                weeklySchedule.getDayOfWeek(),
                weeklySchedule.getStartTime(),
                weeklySchedule.getEndTime()
        );
    }
}
