package com.example.HospitalManagement;


import com.example.HospitalManagement.Entity.Insurance;
import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repository.InsuranceRepository;
import com.example.HospitalManagement.Service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class testInsurance {

    @Autowired
    private InsuranceService insuranceService;


    @Test
    public void testinsu(){
        Insurance insurance= Insurance.builder().policyNumber("HDFC_1234").provider("HDFC").validUntil(LocalDate.of(2030,12,31)).build();

        Patient patient= insuranceService.assignInsuranceToPatient(insurance,1L);
    }

}
