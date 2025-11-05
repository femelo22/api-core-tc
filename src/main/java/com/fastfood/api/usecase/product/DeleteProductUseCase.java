package com.fastfood.api.usecase.product;

import com.fastfood.api.gateways.ProductGateway;
import com.fastfood.api.commons.exceptions.NotFoundException;

public class DeleteProductUseCase {

    private ProductGateway productGateway;

    public  DeleteProductUseCase(ProductGateway  productGateway)
    {
        this.productGateway = productGateway;
    }

    public static DeleteProductUseCase build(ProductGateway productGateway){
        return new DeleteProductUseCase(productGateway);
    }

    public void run(Long id) {
        var product = productGateway.findById(id);
        if (product == null) {
            throw new NotFoundException("Product not found: Id " + id);
        }
        productGateway.deleteImage(id);
    }
}
