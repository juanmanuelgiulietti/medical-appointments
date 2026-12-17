package com.juangiulietti.medicalappointments.weeklyschedule.service;

import com.juangiulietti.medicalappointments.doctor.dto.DoctorResponse;
import com.juangiulietti.medicalappointments.doctor.entity.Doctor;
import com.juangiulietti.medicalappointments.doctor.mapper.DoctorMapper;
import com.juangiulietti.medicalappointments.doctor.repository.DoctorRepository;
import com.juangiulietti.medicalappointments.exception.DuplicateException;
import com.juangiulietti.medicalappointments.exception.NotFoundException;
import com.juangiulietti.medicalappointments.location.entity.Location;
import com.juangiulietti.medicalappointments.location.repository.LocationRepository;
import com.juangiulietti.medicalappointments.specialty.entity.Specialty;
import com.juangiulietti.medicalappointments.weeklyschedule.dto.CreateWeeklyScheduleRequest;
import com.juangiulietti.medicalappointments.weeklyschedule.dto.UpdateWeeklyScheduleRequest;
import com.juangiulietti.medicalappointments.weeklyschedule.dto.WeeklyScheduleResponse;
import com.juangiulietti.medicalappointments.weeklyschedule.entity.WeeklySchedule;
import com.juangiulietti.medicalappointments.weeklyschedule.mapper.WeeklyScheduleMapper;
import com.juangiulietti.medicalappointments.weeklyschedule.repository.WeeklyScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WeeklyScheduleService {
    private final WeeklyScheduleRepository repository;
    private final LocationRepository locationRepository;
    private final DoctorRepository doctorRepository;

    public WeeklyScheduleService(WeeklyScheduleRepository repository, LocationRepository locationRepository, DoctorRepository doctorRepository) {
        this.repository = repository;
        this.locationRepository = locationRepository;
        this.doctorRepository = doctorRepository;
    }

    @Transactional
    public WeeklyScheduleResponse createWeeklySchedule(CreateWeeklyScheduleRequest request){
        Doctor doctor = doctorRepository.findByIdAndUserActiveTrue(request.doctorId())
                .orElseThrow(() -> new NotFoundException("Doctor with id: " + request.doctorId() + " not found"));

        Location location = locationRepository.findById(request.locationId())
                .orElseThrow(() -> new NotFoundException("Location with id: " + request.locationId() + " not found"));

        if (repository.existsByDoctorIdAndDayOfWeekAndStartTimeLessThanAndEndTimeGreaterThan(doctor.getId(), request.dayOfWeek(), request.endTime(), request.startTime())) {
            throw new DuplicateException("Doctor with id: " + doctor.getId() + " already has a weekly schedule overlapping on " + request.dayOfWeek() + " between " + request.startTime() + " and " + request.endTime());
        }

        WeeklySchedule weeklySchedule = new WeeklySchedule(doctor, location, request.dayOfWeek(), request.startTime(), request.endTime());
        WeeklySchedule saved = repository.save(weeklySchedule);
        return WeeklyScheduleMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<WeeklyScheduleResponse> getWeeklyScheduleByDoctorId(Long doctorId){
        doctorRepository.findByIdAndUserActiveTrue(doctorId)
                .orElseThrow(() -> new NotFoundException("Doctor with id: " + doctorId + " not found"));

        return repository.findAllByDoctorId(doctorId).stream()
                .map(WeeklyScheduleMapper::toResponse)
                .toList();
    }

    @Transactional
    public WeeklyScheduleResponse updateWeeklySchedule(UpdateWeeklyScheduleRequest request, Long id){
        WeeklySchedule weeklySchedule = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Weekly schedule with id: " + id + " not found"));

        Location location = locationRepository.findById(request.locationId())
                .orElseThrow(() -> new NotFoundException("Location with id: " + request.locationId() + " not found"));

        Long doctorId = weeklySchedule.getDoctor().getId();

        if (repository.existsByDoctorIdAndDayOfWeekAndStartTimeLessThanAndEndTimeGreaterThanAndIdNot(doctorId, request.dayOfWeek(), request.endTime(), request.startTime(), id)) {
            throw new DuplicateException("Doctor with id: " + doctorId + " already has a weekly schedule overlapping on " + request.dayOfWeek() + " between " + request.startTime() + " and " + request.endTime());
        }

        weeklySchedule.update(location, request.dayOfWeek(), request.startTime(), request.endTime());
        return WeeklyScheduleMapper.toResponse(weeklySchedule);
    }

    @Transactional
    public void deleteWeeklySchedule(Long id){
        WeeklySchedule weeklySchedule = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Weekly schedule with id: " + id + " not found"));

        repository.delete(weeklySchedule);
    }
}
