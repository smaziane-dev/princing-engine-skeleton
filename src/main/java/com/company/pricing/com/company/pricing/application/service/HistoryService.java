package com.company.pricing.application.service;

import com.company.pricing.application.model.PricingResultView;
import com.company.pricing.application.port.out.PricingHistoryPort;
import com.company.pricing.application.usecase.GetPricingHistoryUseCase;

import java.util.List;

public class HistoryService implements GetPricingHistoryUseCase {
    private final PricingHistoryPort pricingHistoryPort;

    public HistoryService(PricingHistoryPort pricingHistoryPort) {
        this.pricingHistoryPort = pricingHistoryPort;
    }

    @Override
    public List<PricingResultView> getHistory() {
        return pricingHistoryPort.findAll();
    }
}
