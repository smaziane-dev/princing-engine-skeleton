package com.company.pricing.interfaces.mapper;

import com.company.pricing.domain.model.Basket;
import com.company.pricing.domain.model.BasketLine;
import com.company.pricing.domain.model.Money;
import com.company.pricing.domain.model.Product;
import com.company.pricing.interfaces.api.dto.BasketRequestDto;

public class BasketDtoMapper {
    public Basket toDomain(BasketRequestDto dto) {
        return new Basket(dto.getCustomerType(), dto.getLines().stream()
                .map(line -> new BasketLine(new Product(line.getSku(), line.getSku(), new Money(line.getUnitPrice())), line.getQuantity()))
                .toList());
    }
}
