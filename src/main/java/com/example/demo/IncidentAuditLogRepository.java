package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentAuditLogRepository extends JpaRepository<IncidentAuditLog, Long> {
}