package com.hospitalManagement.HospitalManagementProject.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    @ManyToOne
    @ToString.Exclude
    @JsonIgnore
    @JoinColumn(nullable = false)//owning side of the relationship
    private Patient patient;

    @ManyToOne
    @ToString.Exclude
    @JsonIgnore
    @JoinColumn(nullable = false)
    private Doctor doctor;
}
