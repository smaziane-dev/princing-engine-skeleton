package com.company.pricing.interfaces.api.dto;

public class PromotionLineDto {
    private String code;
    private String label;
    private String discount;

    public PromotionLineDto() {
    }

    public PromotionLineDto(String code, String label, String discount) {
        this.code = code;
        this.label = label;
        this.discount = discount;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getDiscount() { return discount; }
    public void setDiscount(String discount) { this.discount = discount; }
}
