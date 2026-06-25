package com.chaya.rbacsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chaya.rbacsystem.entity.Bill;

import java.util.List;

public interface BillRepository
        extends JpaRepository<Bill,Long>{

    List<Bill> findByPatientId(Long patientId);
}