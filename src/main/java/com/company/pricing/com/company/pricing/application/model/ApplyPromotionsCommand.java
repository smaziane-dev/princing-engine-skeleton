package com.company.pricing.application.model;

import com.company.pricing.domain.model.Basket;
import com.company.pricing.domain.model.Money;
import com.company.pricing.domain.model.Promotion;

import java.util.List;

public class ApplyPromotionsCommand {
    private final Basket basket;
    private final Money basePrice;
    private final List<Promotion> promotions;

    public ApplyPromotionsCommand(Basket basket, Money basePrice, List<Promotion> promotions) {
        this.basket = basket;
        this.basePrice = basePrice;
        this.promotions = promotions;
    }

    public Basket basket() { return basket; }
    public Money basePrice() { return basePrice; }
    public List<Promotion> promotions() { return promotions; }
}
