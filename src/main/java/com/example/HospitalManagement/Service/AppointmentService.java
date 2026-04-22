package com.example.HospitalManagement.Service;

import com.example.HospitalManagement.Entity.Appointment;
import com.example.HospitalManagement.Entity.Doctor;
import com.example.HospitalManagement.Entity.Patient;
import com.example.HospitalManagement.Repository.AppointmentRepository;
import com.example.HospitalManagement.Repository.DoctorRepository;
import com.example.HospitalManagement.Repository.PatientRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {


    private final AppointmentRepository appointmentRepository;
    private final PatientRepo patientRepo;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment,Long patientId, Long doctorId){
        Patient patient=patientRepo.findById(patientId).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();

        if(appointment.getId() != null){
            throw new IllegalArgumentException("Appointment should not have id");
        }

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointmentRepository.save(appointment);

        return appointment;
    }

    @Transactional
    public Appointment ReAssignDoctor(Long AppointmentId,Long doctorId){
        Appointment appointment = appointmentRepository.findById(AppointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);//this will be automatically update because it is dirtyStage Because this is Transactional State

        doctor.getAppointments().add(appointment);//just for bidirectional consistency

        return appointment;
    }
}
