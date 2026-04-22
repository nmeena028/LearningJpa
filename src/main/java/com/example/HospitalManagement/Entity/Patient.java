package com.example.HospitalManagement.Entity;


import com.example.HospitalManagement.Entity.bloodgroup.BloodGroup;
import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.CascadeType;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length=40)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private LocalDate birthDate;

    private String gender;

    @Column(name = "blood_group")
    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime CreateIt;

    @OneToOne(cascade = {CascadeType.MERGE,CascadeType.PERSIST})
    private Insurance insurance;//owning side


    @OneToMany(mappedBy = "patient",cascade ={CascadeType.REMOVE},orphanRemoval = true,fetch = FetchType.EAGER)
    private List<Appointment> appointments;
}
