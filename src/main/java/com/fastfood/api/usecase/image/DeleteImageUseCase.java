package com.fastfood.api.usecase.image;

import com.fastfood.api.commons.interfaces.service.S3ServicePort;
import com.fastfood.api.gateways.ImageGateway;
import com.fastfood.api.gateways.ProductGateway;

public class DeleteImageUseCase {

    private ImageGateway imageGateway;

    private S3ServicePort s3ServicePort;

    public DeleteImageUseCase(ImageGateway imageGateway, S3ServicePort s3ServicePort){
        this.imageGateway = imageGateway;
        this.s3ServicePort = s3ServicePort;

    }

    public static DeleteImageUseCase build(ImageGateway imageGateway,S3ServicePort s3ServicePort){
        return new DeleteImageUseCase(imageGateway,s3ServicePort);
    }

    public void run(Long idImage) {
        var image = imageGateway.findById(idImage);
        s3ServicePort.deleteFileS3(image.getKeyImage());
        imageGateway.deleteImage(image);
    }
}
