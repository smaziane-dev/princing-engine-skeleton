package com.company.pricing.infrastructure.config;

import com.company.pricing.application.port.in.CalculatePricePort;
import com.company.pricing.application.port.in.SimulateCampaignPort;
import com.company.pricing.application.port.out.*;
import com.company.pricing.application.service.CalculatePriceService;
import com.company.pricing.application.service.SimulationService;
import com.company.pricing.domain.rule.*;
import com.company.pricing.domain.service.PricingEngine;
import com.company.pricing.domain.service.TraceBuilder;
import com.company.pricing.infrastructure.adapter.out.audit.AuditTraceAdapter;
import com.company.pricing.infrastructure.adapter.out.history.PricingHistoryAdapter;
import com.company.pricing.infrastructure.adapter.out.history.mapper.HistoryEntityMapper;
import com.company.pricing.infrastructure.adapter.out.promotion.PromotionCatalogAdapter;
import com.company.pricing.infrastructure.adapter.out.promotion.mapper.PromotionEntityMapper;
import com.company.pricing.infrastructure.adapter.out.time.SystemClockAdapter;
import com.company.pricing.infrastructure.persistence.repository.PricingHistoryRepository;
import com.company.pricing.infrastructure.persistence.repository.PromotionRepository;
import com.company.pricing.interfaces.mapper.BasketDtoMapper;
import com.company.pricing.interfaces.mapper.PricingDtoMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PricingWiringConfig {
    @Bean public BasePriceCalculator basePriceCalculator() { return new BasePriceCalculator(); }
    @Bean public ActivePromotionSelector activePromotionSelector() { return new ActivePromotionSelector(); }
    @Bean public EligibilityEvaluator eligibilityEvaluator() { return new EligibilityEvaluator(); }
    @Bean public CumulPriorityArbitrator cumulPriorityArbitrator() { return new CumulPriorityArbitrator(); }
    @Bean public PromotionApplicator promotionApplicator() { return new PromotionApplicator(); }
    @Bean public TraceBuilder traceBuilder() { return new TraceBuilder(); }

    @Bean
    public PromotionOrchestrator promotionOrchestrator(EligibilityEvaluator e, CumulPriorityArbitrator a) {
        return new PromotionOrchestrator(e, a);
    }

    @Bean
    public PricingEngine pricingEngine(BasePriceCalculator b, ActivePromotionSelector s, PromotionOrchestrator o,
                                       PromotionApplicator a, TraceBuilder t) {
        return new PricingEngine(b, s, o, a, t);
    }

    @Bean public PromotionEntityMapper promotionEntityMapper() { return new PromotionEntityMapper(); }
    @Bean public PromotionCatalogPort promotionCatalogPort(PromotionRepository r, PromotionEntityMapper m) { return new PromotionCatalogAdapter(r, m); }
    @Bean public ClockPort clockPort() { return new SystemClockAdapter(); }
    @Bean public AuditTracePort auditTracePort() { return new AuditTraceAdapter(); }
    @Bean public HistoryEntityMapper historyEntityMapper(ObjectMapper objectMapper) { return new HistoryEntityMapper(objectMapper); }
    @Bean public PricingHistoryPort pricingHistoryPort(PricingHistoryRepository r, HistoryEntityMapper m) { return new PricingHistoryAdapter(r, m); }

    @Bean
    public CalculatePricePort calculatePricePort(PricingEngine e, PromotionCatalogPort p, ClockPort c,
                                                 PricingHistoryPort h, AuditTracePort a) {
        return new CalculatePriceService(e, p, c, h, a);
    }

    @Bean
    public SimulateCampaignPort simulateCampaignPort(PricingEngine e, PromotionCatalogPort p, ClockPort c) {
        return new SimulationService(e, p, c);
    }

    @Bean public BasketDtoMapper basketDtoMapper() { return new BasketDtoMapper(); }
    @Bean public PricingDtoMapper pricingDtoMapper() { return new PricingDtoMapper(); }
}
