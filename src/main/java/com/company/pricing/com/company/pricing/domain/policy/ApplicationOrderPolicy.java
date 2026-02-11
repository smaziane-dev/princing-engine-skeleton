package com.company.pricing.domain.policy;

import com.company.pricing.domain.model.Promotion;

import java.util.Comparator;
import java.util.List;

public class ApplicationOrderPolicy {
    public List<Promotion> order(List<Promotion> promotions) {
        return promotions.stream()
                .sorted(Comparator.comparingInt(Promotion::priority).reversed())
                .toList();
    }
}
