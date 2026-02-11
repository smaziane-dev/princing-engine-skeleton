package com.company.pricing.domain.model;

public class EligibilityResult {
    private final boolean eligible;
    private final String reason;

    private EligibilityResult(boolean eligible, String reason) {
        this.eligible = eligible;
        this.reason = reason;
    }

    public static EligibilityResult eligible() {
        return new EligibilityResult(true, "");
    }

    public static EligibilityResult rejected(String reason) {
        return new EligibilityResult(false, reason);
    }

    public boolean eligible() { return eligible; }
    public String reason() { return reason; }
}
