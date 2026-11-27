package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepo;
    private final IncidentAuditLogRepository auditRepo;

    public IncidentService(IncidentRepository incidentRepo,
                           IncidentAuditLogRepository auditRepo) {
        this.incidentRepo = incidentRepo;
        this.auditRepo = auditRepo;
    }

    @Transactional
    public Incident createIncident(String title, String description, String severity) {
        // 1. Incident save
        Incident incident = incidentRepo.save(new Incident(title, description, severity));

        // 2. Rollback demo-ku mattum (mam-kitta kaattina appuram remove pannunga)
        if ("FAIL".equals(title)) {
            throw new RuntimeException("Simulated failure to test rollback");
        }

        // 3. Audit log save
        auditRepo.save(new IncidentAuditLog(
                incident.getId(),
                "INCIDENT_CREATED",
                "Incident created: " + title));

        return incident;
    }
}