package com.juangiulietti.medicalappointments.scheduleexception.repository;

import com.juangiulietti.medicalappointments.scheduleexception.entity.ScheduleException;
import com.juangiulietti.medicalappointments.scheduleexception.entity.Scope;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleExceptionRepository extends JpaRepository<ScheduleException, Long> {
    List<ScheduleException> findAllByScope(Scope scope);
}
