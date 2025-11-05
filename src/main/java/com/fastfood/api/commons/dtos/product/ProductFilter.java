package com.fastfood.api.commons.dtos.product;

import com.fastfood.api.entities.enums.ProductCategory;

import java.math.BigDecimal;

public record ProductFilter(
        Long id,
        ProductCategory category,
        String name,
        BigDecimal priceLessThan,
        BigDecimal priceGreaterThan,
        String description,
        Boolean active) {

}
