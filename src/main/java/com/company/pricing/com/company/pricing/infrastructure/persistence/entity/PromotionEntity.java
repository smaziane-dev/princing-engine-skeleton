package com.company.pricing.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "promotions")
public class PromotionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code;
    private String label;
    private String scope;
    private String cumulRule;
    private Integer priority;
    private BigDecimal discountRate;
    private BigDecimal minBasketAmount;
    private boolean active;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }
    public String getCumulRule() { return cumulRule; }
    public void setCumulRule(String cumulRule) { this.cumulRule = cumulRule; }
    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }
    public BigDecimal getDiscountRate() { return discountRate; }
    public void setDiscountRate(BigDecimal discountRate) { this.discountRate = discountRate; }
    public BigDecimal getMinBasketAmount() { return minBasketAmount; }
    public void setMinBasketAmount(BigDecimal minBasketAmount) { this.minBasketAmount = minBasketAmount; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
