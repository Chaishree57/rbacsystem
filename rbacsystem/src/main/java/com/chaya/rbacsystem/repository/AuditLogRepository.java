package com.chaya.rbacsystem.repository;

import com.chaya.rbacsystem.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByUserId(Long userId);

    List<AuditLog> findByFileId(Long fileId);

    List<AuditLog> findByAction(String action);
}