package com.company.pricing.domain.rule;

import com.company.pricing.domain.model.*;

import java.util.ArrayList;
import java.util.List;

public class PromotionOrchestrator {
    private final EligibilityEvaluator eligibilityEvaluator;
    private final CumulPriorityArbitrator arbitrator;

    public PromotionOrchestrator(EligibilityEvaluator eligibilityEvaluator, CumulPriorityArbitrator arbitrator) {
        this.eligibilityEvaluator = eligibilityEvaluator;
        this.arbitrator = arbitrator;
    }

    public PromotionPlan plan(Basket basket, Money basePrice, List<Promotion> activePromotions) {
        PromotionPlan plan = new PromotionPlan();
        List<Promotion> eligible = new ArrayList<>();
        for (Promotion promotion : activePromotions) {
            EligibilityResult result = eligibilityEvaluator.evaluate(promotion, basket, basePrice);
            if (result.eligible()) {
                eligible.add(promotion);
            } else {
                plan.addRejected(new RejectedPromotion(promotion.code(), result.reason()));
            }
        }
        arbitrator.arbitrate(eligible).forEach(plan::addSelected);
        return plan;
    }
}
