package com.fastfood.api.commons.dtos.product;

import com.fastfood.api.entities.Product;
import com.fastfood.api.entities.enums.ProductCategory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDTO(
    Long id,
    ProductCategory category,
    String name,
    BigDecimal price,
    String description,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {

    public Product toEntity(){
        return new Product(id, category, name, price, description, active, createdAt, updatedAt);
    }

    public static ProductDTO fromProduct(Product product){
        return new ProductDTO(product.getId(), product.getCategory(), product.getName(), product.getPrice(), product.getDescription(), product.getActive(), product.getCreatedAt(), product.getUpdatedAt());
    }
}
