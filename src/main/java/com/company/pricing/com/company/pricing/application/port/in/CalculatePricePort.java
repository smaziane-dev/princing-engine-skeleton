package com.company.pricing.application.port.in;

import com.company.pricing.application.model.CalculatePriceCommand;
import com.company.pricing.application.model.PricingResultView;

public interface CalculatePricePort {
    PricingResultView calculate(CalculatePriceCommand command);
}
