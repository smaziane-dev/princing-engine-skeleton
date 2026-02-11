package com.company.pricing.domain.rule;

import com.company.pricing.domain.model.Promotion;
import com.company.pricing.domain.model.PromotionCumulRule;

import java.util.Comparator;
import java.util.List;

public class CumulPriorityArbitrator {
    public List<Promotion> arbitrate(List<Promotion> eligiblePromotions) {
        return eligiblePromotions.stream()
                .filter(p -> p.cumulRule() == PromotionCumulRule.EXCLUSIVE)
                .max(Comparator.comparingInt(Promotion::priority))
                .map(List::of)
                .orElse(eligiblePromotions);
    }
}
