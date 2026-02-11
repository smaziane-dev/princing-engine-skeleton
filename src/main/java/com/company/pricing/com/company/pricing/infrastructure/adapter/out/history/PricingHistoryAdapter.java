package com.company.pricing.infrastructure.adapter.out.history;

import com.company.pricing.application.model.PricingResultView;
import com.company.pricing.application.port.out.PricingHistoryPort;
import com.company.pricing.infrastructure.adapter.out.history.mapper.HistoryEntityMapper;
import com.company.pricing.infrastructure.persistence.repository.PricingHistoryRepository;

import java.util.List;

public class PricingHistoryAdapter implements PricingHistoryPort {
    private final PricingHistoryRepository pricingHistoryRepository;
    private final HistoryEntityMapper historyEntityMapper;

    public PricingHistoryAdapter(PricingHistoryRepository pricingHistoryRepository, HistoryEntityMapper historyEntityMapper) {
        this.pricingHistoryRepository = pricingHistoryRepository;
        this.historyEntityMapper = historyEntityMapper;
    }

    @Override
    public void save(PricingResultView resultView) {
        pricingHistoryRepository.save(historyEntityMapper.toEntity(resultView));
    }

    @Override
    public List<PricingResultView> findAll() {
        return pricingHistoryRepository.findAll().stream().map(historyEntityMapper::toView).toList();
    }
}
