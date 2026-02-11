package com.company.pricing.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Promotion {
    private final String code;
    private final String label;
    private final PromotionScope scope;
    private final PromotionCumulRule cumulRule;
    private final int priority;
    private final BigDecimal discountRate;
    private final Money minBasketAmount;
    private final boolean active;

    public Promotion(String code, String label, PromotionScope scope, PromotionCumulRule cumulRule, int priority,
                     BigDecimal discountRate, Money minBasketAmount, boolean active) {
        this.code = Objects.requireNonNull(code, "code is required");
        this.label = label == null ? code : label;
        this.scope = scope == null ? PromotionScope.BASKET : scope;
        this.cumulRule = cumulRule == null ? PromotionCumulRule.CUMULABLE : cumulRule;
        this.priority = priority;
        this.discountRate = discountRate == null ? BigDecimal.ZERO : discountRate;
        this.minBasketAmount = minBasketAmount == null ? Money.ZERO : minBasketAmount;
        this.active = active;
    }

    public String code() { return code; }
    public String label() { return label; }
    public PromotionScope scope() { return scope; }
    public PromotionCumulRule cumulRule() { return cumulRule; }
    public int priority() { return priority; }
    public BigDecimal discountRate() { return discountRate; }
    public Money minBasketAmount() { return minBasketAmount; }
    public boolean active() { return active; }
}
