package com.company.pricing.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Basket {
    private final String customerType;
    private final List<BasketLine> lines;

    public Basket(String customerType, List<BasketLine> lines) {
        this.customerType = customerType == null ? "STANDARD" : customerType;
        this.lines = new ArrayList<>(lines == null ? List.of() : lines);
    }

    public String customerType() { return customerType; }

    public List<BasketLine> lines() {
        return Collections.unmodifiableList(lines);
    }
}
