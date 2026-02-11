package com.company.pricing.interfaces.api.dto;

import java.util.List;

public class PricingResponseDto {
    private String basketId;
    private String basePrice;
    private String finalPrice;
    private List<PromotionLineDto> promotions;
    private List<TraceStepDto> trace;

    public String getBasketId() { return basketId; }
    public void setBasketId(String basketId) { this.basketId = basketId; }
    public String getBasePrice() { return basePrice; }
    public void setBasePrice(String basePrice) { this.basePrice = basePrice; }
    public String getFinalPrice() { return finalPrice; }
    public void setFinalPrice(String finalPrice) { this.finalPrice = finalPrice; }
    public List<PromotionLineDto> getPromotions() { return promotions; }
    public void setPromotions(List<PromotionLineDto> promotions) { this.promotions = promotions; }
    public List<TraceStepDto> getTrace() { return trace; }
    public void setTrace(List<TraceStepDto> trace) { this.trace = trace; }
}
