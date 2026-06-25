package com.chaya.rbacsystem.service;

import com.chaya.rbacsystem.entity.Patient;
import java.util.List;

public interface PatientService {

    Patient save(Patient patient);

    List<Patient> getAll();

    Patient get(Long id);

}