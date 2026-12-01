package com.juangiulietti.medicalappointments.patient.mapper;

import com.juangiulietti.medicalappointments.patient.dto.CreatePatientResponse;
import com.juangiulietti.medicalappointments.patient.dto.PatientResponse;
import com.juangiulietti.medicalappointments.patient.entity.Patient;

public class PatientMapper {
    private PatientMapper(){};

    public static PatientResponse toResponse(Patient patient){
        return new PatientResponse(
                patient.getId(),
                patient.getDocumentNumber(),
                patient.getUser().getFirstName(),
                patient.getUser().getLastName(),
                patient.getUser().getEmail(),
                patient.getUser().getPhoneNumber(),
                patient.getHealthInsurance()
        );
    }

    public static CreatePatientResponse toResponse(Patient patient, String initialPassword){
        return new CreatePatientResponse(
                patient.getId(),
                patient.getDocumentNumber(),
                patient.getUser().getFirstName(),
                patient.getUser().getLastName(),
                patient.getUser().getEmail(),
                patient.getUser().getPhoneNumber(),
                patient.getHealthInsurance(),
                initialPassword
        );
    }
}
