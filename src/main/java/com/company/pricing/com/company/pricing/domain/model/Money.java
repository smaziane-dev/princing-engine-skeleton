package com.company.pricing.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {
    public static final Money ZERO = new Money(BigDecimal.ZERO);
    private final BigDecimal amount;

    public Money(BigDecimal amount) {
        this.amount = normalize(amount);
    }

    public static Money of(double amount) {
        return new Money(BigDecimal.valueOf(amount));
    }

    public BigDecimal amount() {
        return amount;
    }

    public Money add(Money other) {
        return new Money(amount.add(other.amount));
    }

    public Money subtract(Money other) {
        return new Money(amount.subtract(other.amount));
    }

    public Money multiply(int factor) {
        return new Money(amount.multiply(BigDecimal.valueOf(factor)));
    }

    public Money multiply(BigDecimal factor) {
        return new Money(amount.multiply(factor));
    }

    public boolean isGreaterOrEqual(Money other) {
        return amount.compareTo(other.amount) >= 0;
    }

    private static BigDecimal normalize(BigDecimal value) {
        Objects.requireNonNull(value, "amount is required");
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return amount.toPlainString();
    }
}
