package com.juangiulietti.medicalappointments.scheduleexception.controller;

import com.juangiulietti.medicalappointments.scheduleexception.dto.CreateScheduleExceptionRequest;
import com.juangiulietti.medicalappointments.scheduleexception.dto.UpdateScheduleExceptionRequest;
import com.juangiulietti.medicalappointments.scheduleexception.entity.Scope;
import com.juangiulietti.medicalappointments.scheduleexception.service.ScheduleExceptionService;
import com.juangiulietti.medicalappointments.scheduleexception.dto.ScheduleExceptionResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedule-exceptions")
public class ScheduleExceptionController {
    private final ScheduleExceptionService service;

    public ScheduleExceptionController(ScheduleExceptionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScheduleExceptionResponse createScheduleException(@RequestBody @Valid CreateScheduleExceptionRequest request) {
        return service.createScheduleException(request);
    }

    @GetMapping
    public List<ScheduleExceptionResponse> getAllScheduleExceptions(@RequestParam(required = false)Scope scope) {
        return service.getAllScheduleExceptions(scope);
    }

    @PutMapping("/{id}")
    public ScheduleExceptionResponse updateScheduleException(@RequestBody @Valid UpdateScheduleExceptionRequest request, @PathVariable Long id) {
        return service.updateScheduleException(request, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteScheduleException(@PathVariable Long id) {
        service.deleteScheduleException(id);
    }   
}
