package com.chaya.rbacsystem.service;

public interface AuditService {
    void log(Long userId, Long fileId, String action);
}