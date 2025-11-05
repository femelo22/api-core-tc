package com.fastfood.api.commons.interfaces.service;

import com.fastfood.api.commons.dtos.product.ProductFilter;
import com.fastfood.api.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductServicePort {
    Product create(Product product);

    Product update(Long id, Product product);

    void delete(Long id);

    Page<Product> findAllByFilter(ProductFilter filter, Pageable pageable);

    Product findById(Long idProduct);
}
