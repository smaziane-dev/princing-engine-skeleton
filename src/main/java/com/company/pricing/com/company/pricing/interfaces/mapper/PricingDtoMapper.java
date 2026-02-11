package com.company.pricing.interfaces.mapper;

import com.company.pricing.application.model.PricingResultView;
import com.company.pricing.interfaces.api.dto.PricingResponseDto;
import com.company.pricing.interfaces.api.dto.PromotionLineDto;
import com.company.pricing.interfaces.api.dto.TraceStepDto;

public class PricingDtoMapper {
    public PricingResponseDto toDto(PricingResultView view) {
        PricingResponseDto dto = new PricingResponseDto();
        dto.setBasketId(view.basketId());
        dto.setBasePrice(view.basePrice());
        dto.setFinalPrice(view.finalPrice());
        dto.setPromotions(view.appliedPromotions().stream()
                .map(p -> new PromotionLineDto(p.code(), p.label(), p.discount().toString()))
                .toList());
        dto.setTrace(view.trace().steps().stream()
                .map(step -> new TraceStepDto(step.timestamp(), step.message()))
                .toList());
        return dto;
    }
}
