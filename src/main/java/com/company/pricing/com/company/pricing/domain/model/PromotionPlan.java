package com.company.pricing.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PromotionPlan {
    private final List<Promotion> selected = new ArrayList<>();
    private final List<RejectedPromotion> rejected = new ArrayList<>();

    public void addSelected(Promotion promotion) {
        selected.add(promotion);
    }

    public void addRejected(RejectedPromotion promotion) {
        rejected.add(promotion);
    }

    public List<Promotion> selected() { return Collections.unmodifiableList(selected); }
    public List<RejectedPromotion> rejected() { return Collections.unmodifiableList(rejected); }
}
