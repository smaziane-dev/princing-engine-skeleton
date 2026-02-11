package com.company.pricing.domain.model;

import java.util.Objects;

public class Product {
    private final String sku;
    private final String name;
    private final Money unitPrice;

    public Product(String sku, String name, Money unitPrice) {
        this.sku = Objects.requireNonNull(sku, "sku is required");
        this.name = name == null ? sku : name;
        this.unitPrice = Objects.requireNonNull(unitPrice, "unit price is required");
    }

    public String sku() { return sku; }
    public String name() { return name; }
    public Money unitPrice() { return unitPrice; }
}
