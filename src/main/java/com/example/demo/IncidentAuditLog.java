package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incident_audit_logs")
public class IncidentAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "incident_id")
    private Long incidentId;

    private String action;
    private String details;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public IncidentAuditLog() {}

    public IncidentAuditLog(Long incidentId, String action, String details) {
        this.incidentId = incidentId;
        this.action = action;
        this.details = details;
    }

    public Long getId() { return id; }
    public Long getIncidentId() { return incidentId; }
    public String getAction() { return action; }
    public String getDetails() { return details; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}