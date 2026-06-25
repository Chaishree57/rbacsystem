package com.chaya.rbacsystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long fileId;

    private String action; 
    // examples:
    // UPLOAD
    // DOWNLOAD
    // VIEW
    // SHARE

    private LocalDateTime timestamp;
}