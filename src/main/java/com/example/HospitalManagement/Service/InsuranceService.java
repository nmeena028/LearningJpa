package com.example.HospitalManagement.Service;

import com.example.HospitalManagement.Entity.Insurance;
import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repository.InsuranceRepository;
import com.example.HospitalManagement.Repository.PatientRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepo patientRepo;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long id){
        Patient patient= patientRepo.findById(id).orElseThrow(()->new EntityNotFoundException("Patient not found with id "+id));

        patient.setInsurance(insurance);

        insurance.setPatient(patient);//Bidirectional consistency maintain

     return  patient;
    }
}
