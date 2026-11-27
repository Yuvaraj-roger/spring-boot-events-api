package com.example.demo;

public record Event(long id, String source, String severity, String message) {}