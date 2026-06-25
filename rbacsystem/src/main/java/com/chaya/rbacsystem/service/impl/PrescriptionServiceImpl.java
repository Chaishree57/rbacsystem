package com.chaya.rbacsystem.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.chaya.rbacsystem.entity.Prescription;
import com.chaya.rbacsystem.repository.PrescriptionRepository;
import com.chaya.rbacsystem.service.PrescriptionService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository repo;

    public Prescription save(Prescription p){

        p.setCreatedAt(LocalDateTime.now());

        return repo.save(p);
    }

    public List<Prescription> ByPatientName(String name){

        return repo.findByPatientNameIgnoreCase(name);

    }

    public List<Prescription> findAll(){

        return repo.findAll();

    }

}