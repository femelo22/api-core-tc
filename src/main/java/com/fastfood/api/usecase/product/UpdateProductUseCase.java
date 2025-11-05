package com.fastfood.api.usecase.product;

import com.fastfood.api.entities.Product;
import com.fastfood.api.gateways.ProductGateway;
import com.fastfood.api.commons.exceptions.NotFoundException;

public class UpdateProductUseCase {
    private ProductGateway productGateway;

    public  UpdateProductUseCase(ProductGateway  productGateway)
    {
        this.productGateway = productGateway;
    }

    public static UpdateProductUseCase build(ProductGateway productGateway){
        return new UpdateProductUseCase(productGateway);
    }

    public Product run(Long id, Product product) {
        if (productGateway.findById(id) == null) {
            throw new NotFoundException("Product not found: Id " + id);
        }
        return productGateway.update(id, product);
    }
}
