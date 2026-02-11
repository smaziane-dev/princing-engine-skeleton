package com.company.pricing.domain.rule;

import com.company.pricing.domain.model.Promotion;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class ActivePromotionSelector {
    public List<Promotion> select(List<Promotion> promotions, LocalDateTime now) {
        return promotions.stream()
                .filter(Promotion::active)
                .sorted(Comparator.comparingInt(Promotion::priority).reversed())
                .toList();
    }
}
