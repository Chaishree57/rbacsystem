package com.chaya.rbacsystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;

    private String medicine;

    private String dosage;

    private String days;

    @Column(length = 2000)
    private String notes;

    private LocalDateTime createdAt;

}