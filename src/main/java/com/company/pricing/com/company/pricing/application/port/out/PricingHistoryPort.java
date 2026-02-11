package com.company.pricing.application.port.out;

import com.company.pricing.application.model.PricingResultView;

import java.util.List;

public interface PricingHistoryPort {
    void save(PricingResultView resultView);
    List<PricingResultView> findAll();
}
