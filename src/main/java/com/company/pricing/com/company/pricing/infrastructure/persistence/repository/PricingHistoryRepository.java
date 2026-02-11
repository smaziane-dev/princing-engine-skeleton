package com.company.pricing.infrastructure.persistence.repository;

import com.company.pricing.infrastructure.persistence.entity.PricingHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PricingHistoryRepository extends JpaRepository<PricingHistoryEntity, Long> {
}
