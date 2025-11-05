package com.fastfood.api.usecase.image;

import com.fastfood.api.commons.interfaces.service.S3ServicePort;
import com.fastfood.api.entities.Image;
import com.fastfood.api.entities.Product;
import com.fastfood.api.gateways.ImageGateway;
import com.fastfood.api.gateways.ProductGateway;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class ListImagesByProductUseCase {
    private ImageGateway imageGateway;

    private ProductGateway productGateway;


    public ListImagesByProductUseCase(ImageGateway imageGateway,ProductGateway productGateway ){
        this.imageGateway = imageGateway;
        this.productGateway = productGateway;
    }

    public static ListImagesByProductUseCase build(ImageGateway imageGateway,ProductGateway productGateway){
        return new ListImagesByProductUseCase(imageGateway,productGateway);
    }

    public Page<Image> run(Long idProduct, Pageable pageable) {
        Product product = productGateway.findById(idProduct);
        return imageGateway.listImagesByProduct(product, pageable);
    }
}
