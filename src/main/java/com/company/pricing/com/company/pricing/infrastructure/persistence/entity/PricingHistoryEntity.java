package com.company.pricing.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pricing_history")
public class PricingHistoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String basketId;
    private String basePrice;
    private String finalPrice;

    @Lob
    private String payload;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBasketId() { return basketId; }
    public void setBasketId(String basketId) { this.basketId = basketId; }
    public String getBasePrice() { return basePrice; }
    public void setBasePrice(String basePrice) { this.basePrice = basePrice; }
    public String getFinalPrice() { return finalPrice; }
    public void setFinalPrice(String finalPrice) { this.finalPrice = finalPrice; }
    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }
}
