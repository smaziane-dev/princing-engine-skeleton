package com.company.pricing.infrastructure.adapter.out.promotion;

import com.company.pricing.application.port.out.PromotionCatalogPort;
import com.company.pricing.domain.model.Promotion;
import com.company.pricing.infrastructure.adapter.out.promotion.mapper.PromotionEntityMapper;
import com.company.pricing.infrastructure.persistence.repository.PromotionRepository;

import java.util.List;

public class PromotionCatalogAdapter implements PromotionCatalogPort {
    private final PromotionRepository promotionRepository;
    private final PromotionEntityMapper promotionEntityMapper;

    public PromotionCatalogAdapter(PromotionRepository promotionRepository, PromotionEntityMapper promotionEntityMapper) {
        this.promotionRepository = promotionRepository;
        this.promotionEntityMapper = promotionEntityMapper;
    }

    @Override
    public List<Promotion> findAllActive() {
        return promotionRepository.findByActiveTrue().stream()
                .map(promotionEntityMapper::toDomain)
                .toList();
    }
}
