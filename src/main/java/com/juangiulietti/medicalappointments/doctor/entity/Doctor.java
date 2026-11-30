package com.juangiulietti.medicalappointments.doctor.entity;

import com.juangiulietti.medicalappointments.exception.DuplicateException;
import com.juangiulietti.medicalappointments.exception.IllegalException;
import com.juangiulietti.medicalappointments.exception.NotFoundException;
import com.juangiulietti.medicalappointments.specialty.entity.Specialty;
import com.juangiulietti.medicalappointments.user.entity.User;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "doctor")
public class Doctor {
    @Id
    @Column(name = "doctor_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false, unique = true, length = 50)
    private String licenseNumber;

    @ManyToMany
    @JoinTable(
            name = "doctor_specialty",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "specialty_id")
    )
    private Set<Specialty> specialties = new HashSet<>();

    protected Doctor() {}

    public Doctor(User user, String licenseNumber, Set<Specialty> specialties) {
        if (specialties.isEmpty()) {
            throw new IllegalArgumentException("A doctor must have at least one specialty");
        }

        this.user = user;
        this.licenseNumber = licenseNumber.strip();
        this.specialties.addAll(specialties);
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public Set<Specialty> getSpecialties() {
        return specialties;
    }

    public void addSpecialty(Specialty specialty){
        if(specialties.contains(specialty)){
            throw new DuplicateException("Doctor already has specialty " + specialty.getName());
        }

        specialties.add(specialty);
    }

    public void removeSpecialty(Specialty specialty){
        if(!specialties.contains(specialty)){
            throw new NotFoundException("Doctor doesn't have specialty " + specialty.getName());
        }

        if(specialties.size() == 1){
            throw new IllegalException("Cannot remove the only specialty of a doctor");
        }

        specialties.remove(specialty);
    }
}
