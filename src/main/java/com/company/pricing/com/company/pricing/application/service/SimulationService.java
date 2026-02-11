package com.company.pricing.application.service;

import com.company.pricing.application.model.CalculatePriceCommand;
import com.company.pricing.application.model.PricingResultView;
import com.company.pricing.application.port.out.ClockPort;
import com.company.pricing.application.port.out.PromotionCatalogPort;
import com.company.pricing.application.usecase.SimulateCampaignUseCase;
import com.company.pricing.domain.service.PricingEngine;

public class SimulationService implements SimulateCampaignUseCase {
    private final PricingEngine pricingEngine;
    private final PromotionCatalogPort promotionCatalogPort;
    private final ClockPort clockPort;

    public SimulationService(PricingEngine pricingEngine, PromotionCatalogPort promotionCatalogPort, ClockPort clockPort) {
        this.pricingEngine = pricingEngine;
        this.promotionCatalogPort = promotionCatalogPort;
        this.clockPort = clockPort;
    }

    @Override
    public PricingResultView simulate(CalculatePriceCommand command) {
        return pricingEngine.compute(command.basket(), promotionCatalogPort.findAllActive(), clockPort.now());
    }
}
