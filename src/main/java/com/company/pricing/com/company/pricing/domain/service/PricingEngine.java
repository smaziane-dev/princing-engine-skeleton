package com.company.pricing.domain.service;

import com.company.pricing.application.model.PricingResultView;
import com.company.pricing.domain.model.*;
import com.company.pricing.domain.rule.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class PricingEngine {
    private final BasePriceCalculator basePriceCalculator;
    private final ActivePromotionSelector promotionSelector;
    private final PromotionOrchestrator orchestrator;
    private final PromotionApplicator applicator;
    private final TraceBuilder traceBuilder;

    public PricingEngine(BasePriceCalculator basePriceCalculator,
                         ActivePromotionSelector promotionSelector,
                         PromotionOrchestrator orchestrator,
                         PromotionApplicator applicator,
                         TraceBuilder traceBuilder) {
        this.basePriceCalculator = basePriceCalculator;
        this.promotionSelector = promotionSelector;
        this.orchestrator = orchestrator;
        this.applicator = applicator;
        this.traceBuilder = traceBuilder;
    }

    public PricingResultView compute(Basket basket, List<Promotion> promotions, LocalDateTime now) {
        PricingTrace trace = traceBuilder.init();
        Money base = basePriceCalculator.calculate(basket);
        traceBuilder.append(trace, "base price calculated: " + base);

        List<Promotion> active = promotionSelector.select(promotions, now);
        PromotionPlan plan = orchestrator.plan(basket, base, active);
        List<AppliedPromotion> appliedPromotions = applicator.apply(base, plan.selected());

        Money totalDiscount = appliedPromotions.stream().map(AppliedPromotion::discount).reduce(Money.ZERO, Money::add);
        Money finalPrice = base.subtract(totalDiscount);
        traceBuilder.append(trace, "final price calculated: " + finalPrice);

        return new PricingResultView(UUID.randomUUID().toString(), base.toString(), finalPrice.toString(), appliedPromotions, trace);
    }
}
