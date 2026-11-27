package com.example.demo;

import jakarta.validation.constraints.NotBlank;

public record EventRequest(
    @NotBlank String source,
    @NotBlank String severity,
    @NotBlank String message) {}