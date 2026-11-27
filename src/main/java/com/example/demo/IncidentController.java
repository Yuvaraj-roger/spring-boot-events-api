package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
public class IncidentController {

    public record IncidentRequest(
            @NotBlank String title,
            String description,
            @NotBlank String severity) {}

    private final IncidentService service;

    public IncidentController(IncidentService service) {
        this.service = service;
    }

    @PostMapping("/incidents")
    public ResponseEntity<Incident> create(@Valid @RequestBody IncidentRequest req) {
        Incident created = service.createIncident(
                req.title(), req.description(), req.severity());
        return ResponseEntity.status(201).body(created);
    }
}