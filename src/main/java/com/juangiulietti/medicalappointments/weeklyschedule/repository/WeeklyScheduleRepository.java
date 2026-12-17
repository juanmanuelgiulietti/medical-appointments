package com.juangiulietti.medicalappointments.weeklyschedule.repository;

import com.juangiulietti.medicalappointments.weeklyschedule.entity.WeeklySchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

public interface WeeklyScheduleRepository extends JpaRepository<WeeklySchedule, Long> {
    List<WeeklySchedule> findAllByDoctorId(Long doctorId);

    boolean existsByDoctorIdAndDayOfWeekAndStartTimeLessThanAndEndTimeGreaterThan(Long doctorId, DayOfWeek dayOfWeek, LocalTime newEndTime, LocalTime newStartTime);

    boolean existsByDoctorIdAndDayOfWeekAndStartTimeLessThanAndEndTimeGreaterThanAndIdNot(Long doctorId, DayOfWeek dayOfWeek, LocalTime newEndTime, LocalTime newStartTime, Long weeklyScheduleId);
}
