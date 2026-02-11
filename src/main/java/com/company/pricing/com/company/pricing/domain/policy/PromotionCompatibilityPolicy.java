package com.company.pricing.domain.policy;

import com.company.pricing.domain.model.Promotion;
import com.company.pricing.domain.model.PromotionCumulRule;

public class PromotionCompatibilityPolicy {
    public boolean isCompatible(Promotion alreadySelected, Promotion candidate) {
        return alreadySelected.cumulRule() == PromotionCumulRule.CUMULABLE
                && candidate.cumulRule() == PromotionCumulRule.CUMULABLE;
    }
}
