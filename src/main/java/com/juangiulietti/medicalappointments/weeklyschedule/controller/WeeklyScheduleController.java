package com.juangiulietti.medicalappointments.weeklyschedule.controller;

import com.juangiulietti.medicalappointments.weeklyschedule.dto.CreateWeeklyScheduleRequest;
import com.juangiulietti.medicalappointments.weeklyschedule.dto.UpdateWeeklyScheduleRequest;
import com.juangiulietti.medicalappointments.weeklyschedule.dto.WeeklyScheduleResponse;
import com.juangiulietti.medicalappointments.weeklyschedule.service.WeeklyScheduleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weekly-schedules")
public class WeeklyScheduleController {
    private final WeeklyScheduleService service;

    public WeeklyScheduleController(WeeklyScheduleService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WeeklyScheduleResponse createWeeklySchedule(@RequestBody @Valid CreateWeeklyScheduleRequest request) {
        return service.createWeeklySchedule(request);
    }

    @GetMapping
    public List<WeeklyScheduleResponse> getWeeklyScheduleByDoctorId(@RequestParam Long doctorId) {
        return service.getWeeklyScheduleByDoctorId(doctorId);
    }

    @PutMapping("/{id}")
    public WeeklyScheduleResponse updateWeeklySchedule(@RequestBody @Valid UpdateWeeklyScheduleRequest request, @PathVariable Long id) {
        return service.updateWeeklySchedule(request, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWeeklySchedule(@PathVariable Long id) {
        service.deleteWeeklySchedule(id);
    }
}