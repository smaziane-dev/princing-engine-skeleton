package com.company.pricing.infrastructure.adapter.out.audit;

import com.company.pricing.application.port.out.AuditTracePort;
import com.company.pricing.domain.model.PricingTrace;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuditTraceAdapter implements AuditTracePort {
    private static final Logger LOGGER = LoggerFactory.getLogger(AuditTraceAdapter.class);

    @Override
    public void publish(PricingTrace trace) {
        trace.steps().forEach(step -> LOGGER.info("[TRACE] {} - {}", step.timestamp(), step.message()));
    }
}
