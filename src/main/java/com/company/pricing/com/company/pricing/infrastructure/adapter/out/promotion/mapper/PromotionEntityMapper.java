package com.company.pricing.infrastructure.adapter.out.promotion.mapper;

import com.company.pricing.domain.model.Money;
import com.company.pricing.domain.model.Promotion;
import com.company.pricing.domain.model.PromotionCumulRule;
import com.company.pricing.domain.model.PromotionScope;
import com.company.pricing.infrastructure.persistence.entity.PromotionEntity;

public class PromotionEntityMapper {
    public Promotion toDomain(PromotionEntity entity) {
        return new Promotion(
                entity.getCode(),
                entity.getLabel(),
                PromotionScope.valueOf(entity.getScope()),
                PromotionCumulRule.valueOf(entity.getCumulRule()),
                entity.getPriority(),
                entity.getDiscountRate(),
                new Money(entity.getMinBasketAmount()),
                entity.isActive());
    }
}
