package com.company.pricing.application.model;

import com.company.pricing.domain.model.Basket;

public class CalculatePriceCommand {
    private final Basket basket;

    public CalculatePriceCommand(Basket basket) {
        this.basket = basket;
    }

    public Basket basket() {
        return basket;
    }
}
