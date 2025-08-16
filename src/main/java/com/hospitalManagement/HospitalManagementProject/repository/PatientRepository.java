package com.hospitalManagement.HospitalManagementProject.repository;

import com.hospitalManagement.HospitalManagementProject.dto.BloodGroupStats;
import com.hospitalManagement.HospitalManagementProject.dto.CPatientsInfo;
import com.hospitalManagement.HospitalManagementProject.dto.IPatientInfo;
import com.hospitalManagement.HospitalManagementProject.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
//
//    @Query("select p.id  as id, p.name as name, p.email as email from Patient p")
//    List<IPatientInfo> getAllPatientsInfo();
//    List<Patient> findByEmailContaining(String d);
//
//    @Query("select new com.hospitalManagement.HospitalManagementProject.dto.CPatientsInfo(p.id, p.name)"+ "from Patient p")
//    List<CPatientsInfo> getAllPatientsInfoConcrete();
//
//    @Query("select new com.hospitalManagement.HospitalManagementProject.dto.BloodGroupStats(p.bloodGroupType, " + "COUNT(p)) from Patient p group by p.bloodGroupType order by COUNT(p) DESC")
//    List<BloodGroupStats> getBloodGroupStats();
}
