package com.company.pricing.domain.service;

import com.company.pricing.domain.model.PricingTrace;
import com.company.pricing.domain.model.TraceStep;

import java.time.LocalDateTime;

public class TraceBuilder {
    public PricingTrace init() {
        PricingTrace trace = new PricingTrace();
        trace.add(new TraceStep(LocalDateTime.now(), "pricing started"));
        return trace;
    }

    public void append(PricingTrace trace, String message) {
        trace.add(new TraceStep(LocalDateTime.now(), message));
    }
}
