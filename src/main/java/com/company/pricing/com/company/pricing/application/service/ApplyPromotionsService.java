package com.company.pricing.application.service;

import com.company.pricing.application.model.ApplyPromotionsCommand;
import com.company.pricing.application.usecase.ApplyPromotionsUseCase;
import com.company.pricing.domain.model.AppliedPromotion;
import com.company.pricing.domain.rule.PromotionApplicator;

import java.util.List;

public class ApplyPromotionsService implements ApplyPromotionsUseCase {
    private final PromotionApplicator promotionApplicator;

    public ApplyPromotionsService(PromotionApplicator promotionApplicator) {
        this.promotionApplicator = promotionApplicator;
    }

    @Override
    public List<AppliedPromotion> apply(ApplyPromotionsCommand command) {
        return promotionApplicator.apply(command.basePrice(), command.promotions());
    }
}
