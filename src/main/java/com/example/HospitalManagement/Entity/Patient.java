package com.example.HospitalManagement.Entity;


import com.example.HospitalManagement.bloodgroup.BloodGroup;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@ToString
@Entity
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length=40)
    private String name;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime CreateIt;

    @Column(unique = true, nullable = false)
    private String email;

    private LocalDate birthDate;

    private String gender;

    @Column(name = "blood_group")
    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;
}
