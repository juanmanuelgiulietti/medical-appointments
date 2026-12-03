package com.juangiulietti.medicalappointments.patient.entity;

import com.juangiulietti.medicalappointments.user.entity.User;
import jakarta.persistence.*;

import java.util.Locale;

@Entity
@Table(name = "patient")
public class Patient {
    @Id
    @Column(name = "patient_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String documentNumber;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(length = 50)
    private String healthInsurance;

    protected Patient(){}
    public Patient(String documentNumber, User user, String healthInsurance) {
        this.documentNumber = documentNumber.strip().toUpperCase(Locale.ROOT);
        this.user = user;
        if(healthInsurance == null || healthInsurance.isBlank()) {
            this.healthInsurance = null;
        } else {
            this.healthInsurance = healthInsurance.strip();
        }
    }

    public Long getId() {
        return id;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public User getUser() {
        return user;
    }

    public String getHealthInsurance() {
        return healthInsurance;
    }

    public void update(String healthInsurance) {
        if(healthInsurance == null || healthInsurance.isBlank()) {
            this.healthInsurance = null;
        } else {
            this.healthInsurance = healthInsurance.strip();
        }
    }
}
