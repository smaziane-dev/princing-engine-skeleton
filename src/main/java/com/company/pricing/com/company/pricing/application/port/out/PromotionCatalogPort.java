package com.company.pricing.application.port.out;

import com.company.pricing.domain.model.Promotion;

import java.util.List;

public interface PromotionCatalogPort {
    List<Promotion> findAllActive();
}
