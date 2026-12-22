package com.juangiulietti.medicalappointments.scheduleexception.service;

import com.juangiulietti.medicalappointments.doctor.entity.Doctor;
import com.juangiulietti.medicalappointments.doctor.repository.DoctorRepository;
import com.juangiulietti.medicalappointments.exception.NotFoundException;
import com.juangiulietti.medicalappointments.location.entity.Location;
import com.juangiulietti.medicalappointments.location.repository.LocationRepository;
import com.juangiulietti.medicalappointments.scheduleexception.dto.CreateScheduleExceptionRequest;
import com.juangiulietti.medicalappointments.scheduleexception.dto.ScheduleExceptionResponse;
import com.juangiulietti.medicalappointments.scheduleexception.dto.UpdateScheduleExceptionRequest;
import com.juangiulietti.medicalappointments.scheduleexception.entity.ScheduleException;
import com.juangiulietti.medicalappointments.scheduleexception.entity.Scope;
import com.juangiulietti.medicalappointments.scheduleexception.mapper.ScheduleExceptionMapper;
import com.juangiulietti.medicalappointments.scheduleexception.repository.ScheduleExceptionRepository;
import com.juangiulietti.medicalappointments.user.entity.User;
import com.juangiulietti.medicalappointments.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScheduleExceptionService {
    private final ScheduleExceptionRepository repository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final LocationRepository locationRepository;

    public ScheduleExceptionService(ScheduleExceptionRepository repository, DoctorRepository doctorRepository, UserRepository userRepository, LocationRepository locationRepository) {
        this.repository = repository;
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.locationRepository = locationRepository;
    }

    @Transactional
    public ScheduleExceptionResponse createScheduleException(CreateScheduleExceptionRequest request){
        Doctor doctor = request.doctorId() == null
                ? null
                : doctorRepository.findByIdAndUserActiveTrue(request.doctorId())
                .orElseThrow(() -> new NotFoundException("Doctor with id: " + request.doctorId() + " not found"));

        Location location = request.locationId() == null
                ? null
                : locationRepository.findById(request.locationId())
                .orElseThrow(() -> new NotFoundException("Location with id: " + request.locationId() + " not found"));

        User user = userRepository.findById(request.createdById())
                .orElseThrow(() -> new NotFoundException("User with id: " + request.createdById() + " not found"));

        ScheduleException scheduleException = new ScheduleException(request.scope(), doctor, location, request.startAt(), request.endAt(), request.reason(), user);
        ScheduleException saved = repository.save(scheduleException);
        return ScheduleExceptionMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ScheduleExceptionResponse> getAllScheduleExceptions(Scope scope){
        if(scope == null){
            return repository.findAll().stream()
                    .map(ScheduleExceptionMapper::toResponse)
                    .toList();
        }
        return repository.findAllByScope(scope).stream()
                .map(ScheduleExceptionMapper::toResponse)
                .toList();
    }

    @Transactional
    public ScheduleExceptionResponse updateScheduleException(UpdateScheduleExceptionRequest request, Long id){
        ScheduleException scheduleException = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Schedule exception with id: " + id + " not found"));

        scheduleException.update(request.reason());
        return ScheduleExceptionMapper.toResponse(scheduleException);
    }

    @Transactional
    public void deleteScheduleException(Long id){
        ScheduleException scheduleException = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Schedule exception with id: " + id + " not found"));

        repository.delete(scheduleException);
    }
}
