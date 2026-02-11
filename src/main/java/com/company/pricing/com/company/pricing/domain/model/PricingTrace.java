package com.company.pricing.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PricingTrace {
    private final List<TraceStep> steps = new ArrayList<>();

    public void add(TraceStep step) {
        steps.add(step);
    }

    public List<TraceStep> steps() {
        return Collections.unmodifiableList(steps);
    }
}
