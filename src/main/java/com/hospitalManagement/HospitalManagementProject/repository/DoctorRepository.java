package com.hospitalManagement.HospitalManagementProject.repository;

import com.hospitalManagement.HospitalManagementProject.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}