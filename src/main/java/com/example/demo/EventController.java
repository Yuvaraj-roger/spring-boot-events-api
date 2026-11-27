package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class EventController {

    private final List<Event> events = new CopyOnWriteArrayList<>();
    private final Map<String, Event> idempotencyStore = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/events")
    public List<Event> getAll() {
        return events;
    }

    @PostMapping("/events")
    public ResponseEntity<Event> create(
            @RequestHeader(value = "Idempotency-Key", required = false) String key,
            @Valid @RequestBody EventRequest req) {

        if (key == null) {
            return ResponseEntity.status(201).body(save(req));
        }
        Event event = idempotencyStore.computeIfAbsent(key, k -> save(req));
        return ResponseEntity.status(201).body(event);
    }

    private Event save(EventRequest r) {
        Event e = new Event(counter.incrementAndGet(), r.source(), r.severity(), r.message());
        events.add(e);
        return e;
    }
}