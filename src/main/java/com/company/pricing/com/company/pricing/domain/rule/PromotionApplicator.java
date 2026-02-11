package com.company.pricing.domain.rule;

import com.company.pricing.domain.model.AppliedPromotion;
import com.company.pricing.domain.model.Money;
import com.company.pricing.domain.model.Promotion;

import java.util.ArrayList;
import java.util.List;

public class PromotionApplicator {
    public List<AppliedPromotion> apply(Money basePrice, List<Promotion> promotions) {
        List<AppliedPromotion> applied = new ArrayList<>();
        for (Promotion promotion : promotions) {
            Money discount = basePrice.multiply(promotion.discountRate());
            applied.add(new AppliedPromotion(promotion.code(), promotion.label(), discount));
        }
        return applied;
    }
}
