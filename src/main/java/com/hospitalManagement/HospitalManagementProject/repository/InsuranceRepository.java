package com.hospitalManagement.HospitalManagementProject.repository;

import com.hospitalManagement.HospitalManagementProject.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}