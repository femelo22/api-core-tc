package com.fastfood.api.presenters;

import com.fastfood.api.commons.dtos.product.ProductResponseDTO;
import com.fastfood.api.entities.Product;

import java.util.List;
import java.util.stream.Collectors;

public class ProductPresenter {
    public static ProductResponseDTO toProductResponseDTO(Product product){
        return new ProductResponseDTO(
                product.getId(),
                product.getCategory(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getActive(),
                product.getCreatedAt(),
                product.getUpdatedAt());
    }

    public static List<ProductResponseDTO> toProductResponseDtoList(List<Product> productList){
        return productList.stream().map(ProductPresenter::toProductResponseDTO).collect(Collectors.toList());
    }
}
