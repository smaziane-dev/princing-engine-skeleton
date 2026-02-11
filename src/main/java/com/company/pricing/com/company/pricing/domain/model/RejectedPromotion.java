package com.company.pricing.domain.model;

public class RejectedPromotion {
    private final String code;
    private final String reason;

    public RejectedPromotion(String code, String reason) {
        this.code = code;
        this.reason = reason;
    }

    public String code() { return code; }
    public String reason() { return reason; }
}
