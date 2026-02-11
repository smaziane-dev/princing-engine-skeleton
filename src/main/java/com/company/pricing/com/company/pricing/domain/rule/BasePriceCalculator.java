package com.company.pricing.domain.rule;

import com.company.pricing.domain.model.Basket;
import com.company.pricing.domain.model.Money;

public class BasePriceCalculator {
    public Money calculate(Basket basket) {
        return basket.lines().stream()
                .map(line -> line.lineTotal())
                .reduce(Money.ZERO, Money::add);
    }
}
