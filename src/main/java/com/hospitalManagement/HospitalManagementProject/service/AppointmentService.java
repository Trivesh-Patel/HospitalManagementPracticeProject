package com.hospitalManagement.HospitalManagementProject.service;

import com.hospitalManagement.HospitalManagementProject.entity.Appointment;
import com.hospitalManagement.HospitalManagementProject.entity.Doctor;
import com.hospitalManagement.HospitalManagementProject.entity.Patient;
import com.hospitalManagement.HospitalManagementProject.repository.AppointmentRepository;
import com.hospitalManagement.HospitalManagementProject.repository.DoctorRepository;
import com.hospitalManagement.HospitalManagementProject.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment createANewAppointment(Appointment appointment, Long patientId, Long doctorId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentRepository.save(appointment);

        return appointment;
    }
}
