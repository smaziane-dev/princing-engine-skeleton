package com.company.pricing.domain.model;

public class AppliedPromotion {
    private final String code;
    private final String label;
    private final Money discount;

    public AppliedPromotion(String code, String label, Money discount) {
        this.code = code;
        this.label = label;
        this.discount = discount;
    }

    public String code() { return code; }
    public String label() { return label; }
    public Money discount() { return discount; }
}
