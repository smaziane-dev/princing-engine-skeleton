package com.company.pricing.application.model;

import com.company.pricing.domain.model.AppliedPromotion;
import com.company.pricing.domain.model.PricingTrace;

import java.util.List;

public class PricingResultView {
    private final String basketId;
    private final String basePrice;
    private final String finalPrice;
    private final List<AppliedPromotion> appliedPromotions;
    private final PricingTrace trace;

    public PricingResultView(String basketId, String basePrice, String finalPrice,
                             List<AppliedPromotion> appliedPromotions, PricingTrace trace) {
        this.basketId = basketId;
        this.basePrice = basePrice;
        this.finalPrice = finalPrice;
        this.appliedPromotions = appliedPromotions;
        this.trace = trace;
    }

    public String basketId() { return basketId; }
    public String basePrice() { return basePrice; }
    public String finalPrice() { return finalPrice; }
    public List<AppliedPromotion> appliedPromotions() { return appliedPromotions; }
    public PricingTrace trace() { return trace; }
}
