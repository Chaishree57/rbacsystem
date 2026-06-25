package com.chaya.rbacsystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.chaya.rbacsystem.entity.Prescription;
import com.chaya.rbacsystem.service.PrescriptionService;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService service;

    // doctor creates prescription
    @PostMapping
    public Prescription create(@RequestBody Prescription p){

        return service.save(p);

    }

    // pharmacist search by patient name
    @GetMapping("/search")
    public List<Prescription> search(@RequestParam String patientName){

        return service.ByPatientName(patientName);

    }

    // patient view all prescriptions
    @GetMapping
    public List<Prescription> all(){

        return service.findAll();

    }

}