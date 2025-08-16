package com.hospitalManagement.HospitalManagementProject;

import com.hospitalManagement.HospitalManagementProject.entity.Appointment;
import com.hospitalManagement.HospitalManagementProject.entity.Insurance;
import com.hospitalManagement.HospitalManagementProject.repository.InsuranceRepository;
import com.hospitalManagement.HospitalManagementProject.service.AppointmentService;
import com.hospitalManagement.HospitalManagementProject.service.InsuranceService;
import com.hospitalManagement.HospitalManagementProject.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceServiceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private PatientService patientService;

    @Autowired
    AppointmentService appointmentService;

    @Test
    public void testAssignInsuranceToPatient(){
        Insurance insurance = Insurance.builder()
                .provider("HDFC")
                .policyNumber("HDFC_2233")
                .validUntil(LocalDate.of(2030,1,1))
                .build();

        var updatedInsurance = insuranceService.assignInsuranceToPatient(insurance, 1L);

        System.out.println(updatedInsurance);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,8,10, 11,30,11))
                .reason("Diabetes")
                .build();

        var updatedAppointment = appointmentService.createANewAppointment(appointment,1L, 2L);

        System.out.println(updatedAppointment);

        patientService.deletePatient(1L);
    }
}
