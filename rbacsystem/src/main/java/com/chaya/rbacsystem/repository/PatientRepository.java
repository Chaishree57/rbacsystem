package com.chaya.rbacsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chaya.rbacsystem.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{
}