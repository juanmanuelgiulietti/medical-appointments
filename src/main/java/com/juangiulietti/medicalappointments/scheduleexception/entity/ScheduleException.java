package com.juangiulietti.medicalappointments.scheduleexception.entity;

import com.juangiulietti.medicalappointments.doctor.entity.Doctor;
import com.juangiulietti.medicalappointments.exception.InvalidDataException;
import com.juangiulietti.medicalappointments.location.entity.Location;
import com.juangiulietti.medicalappointments.user.entity.User;
import jakarta.persistence.*;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "schedule_exception")
public class ScheduleException {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_exception_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Scope scope;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;

    @Column(nullable = false)
    private LocalDateTime startAt;

    @Column(nullable = false)
    private LocalDateTime endAt;

    @Column(nullable = false)
    private String reason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @Generated(event = EventType.INSERT)
    @Column(nullable = false, insertable = false, updatable = false)
    private Instant createdAt;

    protected ScheduleException(){}
    public ScheduleException(Scope scope, Doctor doctor, Location location, LocalDateTime startAt, LocalDateTime endAt, String reason, User createdBy) {
        if (!endAt.isAfter(startAt)) {
            throw new InvalidDataException("End date and time must be after start date and time");
        }

        boolean isValidScope = switch (scope) {
            case GENERAL -> doctor == null && location == null;
            case LOCATION -> doctor == null && location != null;
            case DOCTOR -> doctor != null && location == null;
        };

        if (!isValidScope) {
            throw new InvalidDataException("Invalid combination of scope, doctor and location for scope " + scope);
        }

        this.scope = scope;
        this.doctor = doctor;
        this.location = location;
        this.startAt = startAt;
        this.endAt = endAt;
        this.reason = reason.strip();
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public Scope getScope() {
        return scope;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Location getLocation() {
        return location;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public String getReason() {
        return reason;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void update(String reason){
        this.reason = reason.strip();
    }
}
