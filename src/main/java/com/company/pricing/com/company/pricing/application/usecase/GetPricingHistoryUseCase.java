package com.company.pricing.application.usecase;

import com.company.pricing.application.model.PricingResultView;

import java.util.List;

public interface GetPricingHistoryUseCase {
    List<PricingResultView> getHistory();
}
