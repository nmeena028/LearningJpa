package com.example.HospitalManagement.dto;


import com.example.HospitalManagement.bloodgroup.BloodGroup;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupResposnseEntity {

    private BloodGroup bloodGroupType;
    private Long count;

}
