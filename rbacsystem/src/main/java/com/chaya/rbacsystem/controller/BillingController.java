package com.chaya.rbacsystem.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.chaya.rbacsystem.entity.Bill;
import com.chaya.rbacsystem.repository.BillRepository;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor
public class BillingController {

    private final BillRepository repo;

    @PostMapping
    public Bill create(@RequestBody Bill bill){

        bill.setCreatedAt(LocalDateTime.now());

        return repo.save(bill);
    }

    @GetMapping("/patient/{id}")
    public List<Bill> byPatient(@PathVariable Long id){

        return repo.findByPatientId(id);
    }
}