package com.company.pricing.application.usecase;

import com.company.pricing.application.model.ApplyPromotionsCommand;
import com.company.pricing.domain.model.AppliedPromotion;

import java.util.List;

public interface ApplyPromotionsUseCase {
    List<AppliedPromotion> apply(ApplyPromotionsCommand command);
}
