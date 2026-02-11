package com.company.pricing.domain.rule;

import com.company.pricing.domain.model.Basket;
import com.company.pricing.domain.model.EligibilityResult;
import com.company.pricing.domain.model.Money;
import com.company.pricing.domain.model.Promotion;

public class EligibilityEvaluator {
    public EligibilityResult evaluate(Promotion promotion, Basket basket, Money basePrice) {
        if (!basePrice.isGreaterOrEqual(promotion.minBasketAmount())) {
            return EligibilityResult.rejected("minimum basket amount not reached");
        }
        return EligibilityResult.eligible();
    }
}
