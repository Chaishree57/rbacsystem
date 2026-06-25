package com.chaya.rbacsystem.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.chaya.rbacsystem.entity.Patient;
import com.chaya.rbacsystem.repository.PatientRepository;
import com.chaya.rbacsystem.service.PatientService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repo;

    public Patient save(Patient patient){
        return repo.save(patient);
    }

    public List<Patient> getAll(){
        return repo.findAll();
    }

    public Patient get(Long id){
        return repo.findById(id).orElseThrow();
    }
}