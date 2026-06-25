package com.chaya.rbacsystem.service;

import com.chaya.rbacsystem.entity.Prescription;

import java.util.List;

public interface PrescriptionService {

    Prescription save(Prescription p);

    List<Prescription> ByPatientName(String name);

    List<Prescription> findAll();

}