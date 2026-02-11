package com.company.pricing.interfaces.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public class BasketRequestDto {
    @NotBlank
    private String customerType;
    @NotNull
    private List<LineDto> lines;

    public String getCustomerType() { return customerType; }
    public void setCustomerType(String customerType) { this.customerType = customerType; }
    public List<LineDto> getLines() { return lines; }
    public void setLines(List<LineDto> lines) { this.lines = lines; }

    public static class LineDto {
        @NotBlank
        private String sku;
        @NotNull
        private BigDecimal unitPrice;
        @Min(1)
        private int quantity;

        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }
        public BigDecimal getUnitPrice() { return unitPrice; }
        public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}
