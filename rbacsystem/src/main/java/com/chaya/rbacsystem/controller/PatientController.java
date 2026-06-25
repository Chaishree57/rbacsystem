package com.chaya.rbacsystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.chaya.rbacsystem.entity.Patient;
import com.chaya.rbacsystem.service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @PostMapping
    public Patient create(@RequestBody Patient patient){
        return service.save(patient);
    }

    @GetMapping
    public List<Patient> all(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Patient get(@PathVariable Long id){
        return service.get(id);
    }
}