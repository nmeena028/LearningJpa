package com.example.HospitalManagement.Service;


import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repository.PatientRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepo patientrepo;


    @Transactional
//    @Transactional ensures that database operations are executed safely in a single transaction — either all changes are committed or everything is rolled back if an error occurs.
    public Patient getbyid(Long Id){
        Patient p1= patientrepo.findById(Id).orElseThrow(()->new IllegalArgumentException("Patient not found"));

        Patient p2=patientrepo.findById(Id).orElseThrow(()->new IllegalArgumentException("Patient not found"));

        p1.setName("yo yo");
        System.out.println(p1==p2);

        return p1;
    }

    public void DeleteById(Long id){
        patientrepo.deleteById(id);
    }
}
