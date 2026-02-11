package com.company.pricing.domain.model;

import java.util.Objects;

public class BasketLine {
    private final Product product;
    private final int quantity;

    public BasketLine(Product product, int quantity) {
        this.product = Objects.requireNonNull(product, "product is required");
        this.quantity = Math.max(1, quantity);
    }

    public Product product() { return product; }
    public int quantity() { return quantity; }

    public Money lineTotal() {
        return product.unitPrice().multiply(quantity);
    }
}
