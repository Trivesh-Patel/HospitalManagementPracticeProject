package com.hospitalManagement.HospitalManagementProject.service;

import com.hospitalManagement.HospitalManagementProject.entity.Insurance;
import com.hospitalManagement.HospitalManagementProject.entity.Patient;
import com.hospitalManagement.HospitalManagementProject.repository.InsuranceRepository;
import com.hospitalManagement.HospitalManagementProject.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;

    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance, Long patientId){

        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(insurance);

        insurance.setPatient(patient);

        return insurance;
    }
}
