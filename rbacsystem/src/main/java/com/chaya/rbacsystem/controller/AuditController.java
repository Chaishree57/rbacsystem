package com.chaya.rbacsystem.controller;

import com.chaya.rbacsystem.entity.AuditLog;
import com.chaya.rbacsystem.repository.AuditLogRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditLogRepository auditLogRepository;

    // all logs
    @GetMapping("/all")
    public ResponseEntity<List<AuditLog>> allLogs() {

        return ResponseEntity.ok(

                auditLogRepository.findAll()
        );
    }

    // logs by user
    @GetMapping("/user/{id}")
    public ResponseEntity<List<AuditLog>> logsByUser(

            @PathVariable Long id
    ) {

        return ResponseEntity.ok(

                auditLogRepository.findByUserId(id)
        );
    }

    // logs by file
    @GetMapping("/file/{id}")
    public ResponseEntity<List<AuditLog>> logsByFile(

            @PathVariable Long id
    ) {

        return ResponseEntity.ok(

                auditLogRepository.findByFileId(id)
        );
    }
}