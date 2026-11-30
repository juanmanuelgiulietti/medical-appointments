package com.juangiulietti.medicalappointments.doctor.service;

import com.juangiulietti.medicalappointments.doctor.dto.CreateDoctorRequest;
import com.juangiulietti.medicalappointments.doctor.dto.CreateDoctorResponse;
import com.juangiulietti.medicalappointments.doctor.dto.DoctorResponse;
import com.juangiulietti.medicalappointments.doctor.dto.UpdateDoctorRequest;
import com.juangiulietti.medicalappointments.doctor.entity.Doctor;
import com.juangiulietti.medicalappointments.doctor.mapper.DoctorMapper;
import com.juangiulietti.medicalappointments.doctor.repository.DoctorRepository;
import com.juangiulietti.medicalappointments.exception.DuplicateException;
import com.juangiulietti.medicalappointments.exception.NotFoundException;
import com.juangiulietti.medicalappointments.specialty.entity.Specialty;
import com.juangiulietti.medicalappointments.specialty.repository.SpecialtyRepository;
import com.juangiulietti.medicalappointments.user.entity.UserRole;
import com.juangiulietti.medicalappointments.user.result.CreatedUser;
import com.juangiulietti.medicalappointments.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class DoctorService {
    private final DoctorRepository repository;
    private final SpecialtyRepository specialtyRepository;
    private final UserService userService;

    public DoctorService(DoctorRepository repository, SpecialtyRepository specialtyRepository, UserService userService) {
        this.repository = repository;
        this.specialtyRepository = specialtyRepository;
        this.userService = userService;
    }

    @Transactional
    public CreateDoctorResponse createDoctor(CreateDoctorRequest request) {
        String normalizedLicense = request.licenseNumber().strip();

        if (repository.existsByLicenseNumber(normalizedLicense)) {
            throw new DuplicateException("Doctor with license number: " + normalizedLicense + " already exists");
        }

        Set<Specialty> specialties = new HashSet<>();
        for (Long id : request.specialtyIds()) {
            Specialty specialty = specialtyRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Specialty with id : " + id + " not found"));

            specialties.add(specialty);
        }

        CreatedUser createdUser = userService.createUser(request.firstName(), request.lastName(), request.email(), request.phoneNumber(), UserRole.DOCTOR);
        Doctor doctor = new Doctor(createdUser.user(), normalizedLicense, specialties);
        Doctor saved = repository.save(doctor);
        return DoctorMapper.toResponse(saved, createdUser.initialPassword());
    }

    @Transactional(readOnly = true)
    public List<DoctorResponse> getAllDoctors() {
        return repository.findAllByUserActiveTrue().stream()
                .map(DoctorMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(Long id){
        Doctor doctor = repository.findByIdAndUserActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Doctor with id: " + id + " not found"));

        return DoctorMapper.toResponse(doctor);
    }

    @Transactional
    public DoctorResponse updateDoctor(Long id, UpdateDoctorRequest request){
        Doctor doctor = repository.findByIdAndUserActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Doctor " + id + " not found"));

        doctor.getUser().update(request.firstName(), request.lastName(), request.phoneNumber());
        return DoctorMapper.toResponse(doctor);
    }

    @Transactional
    public void deactivateDoctor(Long id){
        Doctor doctor = repository.findByIdAndUserActiveTrue(id)
                .orElseThrow(() -> new NotFoundException("Doctor " + id + " not found"));

        doctor.getUser().deactivate();
    }

    @Transactional
    public DoctorResponse addSpecialty(Long doctorId, Long specialtyId){
        Doctor doctor = repository.findByIdAndUserActiveTrue(doctorId)
                .orElseThrow(() -> new NotFoundException("Doctor with id: " + doctorId + " not found"));

        Specialty specialty = specialtyRepository.findById(specialtyId)
                .orElseThrow(() -> new NotFoundException("Specialty with id : " + specialtyId + " not found"));

        doctor.addSpecialty(specialty);
        return DoctorMapper.toResponse(doctor);
    }

    @Transactional
    public DoctorResponse removeSpecialty(Long doctorId, Long specialtyId){
        Doctor doctor = repository.findByIdAndUserActiveTrue(doctorId)
                .orElseThrow(() -> new NotFoundException("Doctor with id: " + doctorId + " not found"));

        Specialty specialty = specialtyRepository.findById(specialtyId)
                .orElseThrow(() -> new NotFoundException("Specialty with id : " + specialtyId + " not found"));

        doctor.removeSpecialty(specialty);
        return DoctorMapper.toResponse(doctor);
    }
}