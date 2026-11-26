package com.juangiulietti.medicalappointments.doctor.mapper;

import com.juangiulietti.medicalappointments.doctor.dto.CreateDoctorResponse;
import com.juangiulietti.medicalappointments.doctor.dto.DoctorResponse;
import com.juangiulietti.medicalappointments.doctor.entity.Doctor;
import com.juangiulietti.medicalappointments.specialty.mapper.SpecialtyMapper;

public class DoctorMapper {
    private DoctorMapper() {}

    public static DoctorResponse toResponse(Doctor doctor){
        return new DoctorResponse(
                doctor.getId(),
                doctor.getLicenseNumber(),
                doctor.getUser().getFirstName(),
                doctor.getUser().getLastName(),
                doctor.getUser().getEmail(),
                doctor.getUser().getPhoneNumber(),
                doctor.getSpecialties().stream().map(SpecialtyMapper::toResponse).toList()
        );
    }

    public static CreateDoctorResponse toResponse(Doctor doctor, String initialPassword){
        return new CreateDoctorResponse(
                doctor.getId(),
                doctor.getLicenseNumber(),
                doctor.getUser().getFirstName(),
                doctor.getUser().getLastName(),
                doctor.getUser().getEmail(),
                doctor.getUser().getPhoneNumber(),
                initialPassword,
                doctor.getSpecialties().stream().map(SpecialtyMapper::toResponse).toList()
        );
    }
}
