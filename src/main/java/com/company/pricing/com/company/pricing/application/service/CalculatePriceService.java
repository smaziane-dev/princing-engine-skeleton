package com.company.pricing.application.service;

import com.company.pricing.application.model.CalculatePriceCommand;
import com.company.pricing.application.model.PricingResultView;
import com.company.pricing.application.port.out.*;
import com.company.pricing.application.usecase.CalculatePriceUseCase;
import com.company.pricing.domain.service.PricingEngine;

public class CalculatePriceService implements CalculatePriceUseCase {
    private final PricingEngine pricingEngine;
    private final PromotionCatalogPort promotionCatalogPort;
    private final ClockPort clockPort;
    private final PricingHistoryPort pricingHistoryPort;
    private final AuditTracePort auditTracePort;

    public CalculatePriceService(PricingEngine pricingEngine,
                                 PromotionCatalogPort promotionCatalogPort,
                                 ClockPort clockPort,
                                 PricingHistoryPort pricingHistoryPort,
                                 AuditTracePort auditTracePort) {
        this.pricingEngine = pricingEngine;
        this.promotionCatalogPort = promotionCatalogPort;
        this.clockPort = clockPort;
        this.pricingHistoryPort = pricingHistoryPort;
        this.auditTracePort = auditTracePort;
    }

    @Override
    public PricingResultView calculate(CalculatePriceCommand command) {
        PricingResultView result = pricingEngine.compute(command.basket(), promotionCatalogPort.findAllActive(), clockPort.now());
        pricingHistoryPort.save(result);
        auditTracePort.publish(result.trace());
        return result;
    }
}
