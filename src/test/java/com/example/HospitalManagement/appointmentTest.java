package com.example.HospitalManagement;


import com.example.HospitalManagement.Entity.Appointment;
import com.example.HospitalManagement.Repository.AppointmentRepository;
import com.example.HospitalManagement.Service.AppointmentService;
import com.example.HospitalManagement.Service.PatientService;
import org.aspectj.weaver.ast.Var;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;


@SpringBootTest
public class appointmentTest {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientService patientService;


    @Test
    public void CreateAppointment(){
        Appointment appointment=Appointment.builder().localDateTime(LocalDateTime.of(2026,4,21,14,0)).reason("Cancer").build();

        var newAppointment=appointmentService.createAppointment(appointment,2L,1L);

        System.out.println(newAppointment);

        appointmentService.ReAssignDoctor(appointment.getId(), 3L);
    }

    @Test
    public void justforPractice(){
        Appointment appointment=Appointment.builder().localDateTime(LocalDateTime.of(2026,8,12,12,00)).reason("Miagran").build();
         var fristAppointment=appointmentService.createAppointment(appointment,1L,1L);

        Appointment appointment2=Appointment.builder().localDateTime(LocalDateTime.of(2026,8,12,12,00)).reason("Suger").build();
        var SecondAppointment=appointmentService.createAppointment(appointment2,1L,3L);

        Appointment appointment3=Appointment.builder().localDateTime(LocalDateTime.of(2026,8,12,12,00)).reason("Hairfall").build();
        var ThirdAppointment=appointmentService.createAppointment(appointment3,1L,4L);

        System.out.println(fristAppointment+"\n"+SecondAppointment+"\n"+ThirdAppointment);

        patientService.DeleteById(1L);// after check this test we learn if patient are delete so hibernate(@OneToMany(cascade ={CascadeType.REMOVE},orphanRemoval = true)) automatically delete the all appointment of this patient
    }
}
