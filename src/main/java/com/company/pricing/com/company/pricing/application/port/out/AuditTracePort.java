package com.company.pricing.application.port.out;

import com.company.pricing.domain.model.PricingTrace;

public interface AuditTracePort {
    void publish(PricingTrace trace);
}
