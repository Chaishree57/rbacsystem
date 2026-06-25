package com.chaya.rbacsystem.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.chaya.rbacsystem.entity.AuditLog;
import com.chaya.rbacsystem.repository.AuditLogRepository;
import com.chaya.rbacsystem.service.AuditService;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository auditLogRepository;

    @Override
    public void log(Long userId, Long fileId, String action) {

        AuditLog log = AuditLog.builder()
                .userId(userId)
                .fileId(fileId)
                .action(action)
                .timestamp(LocalDateTime.now())
                .build();

        auditLogRepository.save(log);
    }
}