package com.company.pricing.interfaces.api;

import com.company.pricing.application.model.CalculatePriceCommand;
import com.company.pricing.application.port.in.SimulateCampaignPort;
import com.company.pricing.interfaces.api.dto.BasketRequestDto;
import com.company.pricing.interfaces.api.dto.PricingResponseDto;
import com.company.pricing.interfaces.mapper.BasketDtoMapper;
import com.company.pricing.interfaces.mapper.PricingDtoMapper;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pricing/simulate")
public class SimulationController {
    private final SimulateCampaignPort simulateCampaignPort;
    private final BasketDtoMapper basketDtoMapper;
    private final PricingDtoMapper pricingDtoMapper;

    public SimulationController(SimulateCampaignPort simulateCampaignPort, BasketDtoMapper basketDtoMapper, PricingDtoMapper pricingDtoMapper) {
        this.simulateCampaignPort = simulateCampaignPort;
        this.basketDtoMapper = basketDtoMapper;
        this.pricingDtoMapper = pricingDtoMapper;
    }

    @PostMapping
    public PricingResponseDto simulate(@Valid @RequestBody BasketRequestDto request) {
        return pricingDtoMapper.toDto(simulateCampaignPort.simulate(new CalculatePriceCommand(basketDtoMapper.toDomain(request))));
    }
}
