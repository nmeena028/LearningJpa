package com.example.HospitalManagement;

import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repository.PatientRepo;
import com.example.HospitalManagement.Service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class test {

    @Autowired
    private PatientRepo patientrepo;

    @Autowired
    private PatientService patientService;


    @Test
    public void testPAtientRepo()
    {
       List<Patient> allpatient= patientrepo.findAll();
        System.out.println(allpatient);
    }

    @Test
    public void seetransicationcycle(){
      Patient p=  patientService.getbyid(1L);
        System.out.println(p);
    }
}
