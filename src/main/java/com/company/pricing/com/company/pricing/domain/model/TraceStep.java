package com.company.pricing.domain.model;

import java.time.LocalDateTime;

public class TraceStep {
    private final LocalDateTime timestamp;
    private final String message;

    public TraceStep(LocalDateTime timestamp, String message) {
        this.timestamp = timestamp;
        this.message = message;
    }

    public LocalDateTime timestamp() { return timestamp; }
    public String message() { return message; }
}
