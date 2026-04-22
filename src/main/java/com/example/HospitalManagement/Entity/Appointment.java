package com.example.HospitalManagement.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime localDateTime;

    @Column(length = 500)
    private String reason;

    @ManyToOne(fetch = FetchType.LAZY) // for not find the doctor if we are find Appointment
    @JoinColumn(name = "patient_id",nullable = false)
    @ToString.Exclude
    private Patient patient;

    @ManyToOne
    @ToString.Exclude
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

}
