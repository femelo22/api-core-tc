package com.fastfood.api.usecase.product;

import com.fastfood.api.entities.Product;
import com.fastfood.api.gateways.ProductGateway;

public class CreateProductUseCase {
    private ProductGateway productGateway;

    public  CreateProductUseCase(ProductGateway  productGateway)
    {
        this.productGateway = productGateway;
    }

    public static CreateProductUseCase build(ProductGateway productGateway){
        return new CreateProductUseCase(productGateway);
    }

    public Product run(Product product) {
        product.setActive(Boolean.TRUE);
        return productGateway.create(product);
    }


}
