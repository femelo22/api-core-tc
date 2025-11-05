package com.fastfood.api.usecase.image;

import com.fastfood.api.entities.Image;
import com.fastfood.api.gateways.ImageGateway;


public class FindImageByIdUseCase {

    private ImageGateway imageGateway;


    public FindImageByIdUseCase(ImageGateway imageGateway ){
        this.imageGateway = imageGateway;
    }

    public static FindImageByIdUseCase build(ImageGateway imageGateway){
        return new FindImageByIdUseCase(imageGateway);
    }

    public Image run(Long idImage) {

        return imageGateway.findById(idImage);
    }

}
