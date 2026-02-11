package com.company.pricing.interfaces.api;

import com.company.pricing.application.model.CalculatePriceCommand;
import com.company.pricing.application.port.in.CalculatePricePort;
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
@RequestMapping("/api/pricing")
public class PricingController {
    private final CalculatePricePort calculatePricePort;
    private final BasketDtoMapper basketDtoMapper;
    private final PricingDtoMapper pricingDtoMapper;

    public PricingController(CalculatePricePort calculatePricePort, BasketDtoMapper basketDtoMapper, PricingDtoMapper pricingDtoMapper) {
        this.calculatePricePort = calculatePricePort;
        this.basketDtoMapper = basketDtoMapper;
        this.pricingDtoMapper = pricingDtoMapper;
    }

    @PostMapping
    public PricingResponseDto calculate(@Valid @RequestBody BasketRequestDto request) {
        return pricingDtoMapper.toDto(calculatePricePort.calculate(new CalculatePriceCommand(basketDtoMapper.toDomain(request))));
    }
}
