package com.hospitalManagement.HospitalManagementProject.dto;

import com.hospitalManagement.HospitalManagementProject.entity.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {

    private final BloodGroupType bloodGroupType;
    private final int Count;
}
