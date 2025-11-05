package com.fastfood.api.usecase.product;

import com.fastfood.api.entities.Product;
import com.fastfood.api.gateways.ProductGateway;
import com.fastfood.api.commons.dtos.product.ProductFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class FindAllByFilterProductUseCase {
    private ProductGateway productGateway;

    public  FindAllByFilterProductUseCase(ProductGateway  productGateway)
    {
        this.productGateway = productGateway;
    }

    public static FindAllByFilterProductUseCase build(ProductGateway productGateway){
        return new FindAllByFilterProductUseCase(productGateway);
    }

    public Page<Product> run(ProductFilter filter, Pageable pageable) {
        return productGateway.findAllByFilter(filter, pageable);
    }
}
