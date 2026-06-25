package com.chaya.rbacsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chaya.rbacsystem.entity.Prescription;

import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription,Long>{

    List<Prescription> findByPatientNameIgnoreCase(String patientName);

}