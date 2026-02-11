package com.company.pricing.infrastructure.adapter.out.history.mapper;

import com.company.pricing.application.model.PricingResultView;
import com.company.pricing.infrastructure.persistence.entity.PricingHistoryEntity;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class HistoryEntityMapper {
    private final ObjectMapper objectMapper;

    public HistoryEntityMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public PricingHistoryEntity toEntity(PricingResultView view) {
        PricingHistoryEntity entity = new PricingHistoryEntity();
        entity.setBasketId(view.basketId());
        entity.setBasePrice(view.basePrice());
        entity.setFinalPrice(view.finalPrice());
        try {
            entity.setPayload(objectMapper.writeValueAsString(view));
        } catch (JsonProcessingException e) {
            entity.setPayload("{}");
        }
        return entity;
    }

    public PricingResultView toView(PricingHistoryEntity entity) {
        try {
            return objectMapper.readValue(entity.getPayload(), PricingResultView.class);
        } catch (Exception e) {
            return new PricingResultView(entity.getBasketId(), entity.getBasePrice(), entity.getFinalPrice(), java.util.List.of(), new com.company.pricing.domain.model.PricingTrace());
        }
    }
}
