package com.example.HospitalManagement;

import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repository.PatientRepo;
import com.example.HospitalManagement.Service.PatientService;
import com.example.HospitalManagement.bloodgroup.BloodGroup;
import com.example.HospitalManagement.dto.BloodGroupResposnseEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

import static com.example.HospitalManagement.bloodgroup.BloodGroup.AB_POSITIVE;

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
    public void   seetransicationcycle() {
//      Patient p=  patientService.getbyid(1L);
//        System.out.println(p);
//    }

//     List<Patient> patient=patientrepo.findByBirthDateOrEmail(LocalDate.of(2001,3,22),"sneha@gmail.com");

//     List<Patient> patient=patientrepo.findByBloodGroup(AB_POSITIVE);

//     List<Patient> patient=patientrepo.findByBornAfterDate(LocalDate.of(1997,7,14));

//      List<Object[]> patient=patientrepo.countEachBloodGroupType();
        List<BloodGroupResposnseEntity> PatientBloodGroupList=patientrepo.countEachBloodGroupType();

        Page<Patient> patient=patientrepo.findAllPatients(PageRequest.of(0,5, Sort.by("name")));

//        for(BloodGroupResposnseEntity blood:PatientBloodGroupList){
//            System.out.println(blood);
//        }

     for (Patient p: patient){
         System.out.println(p);}
     }
}
