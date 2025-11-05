package com.fastfood.api.usecase.image;

import com.fastfood.api.commons.interfaces.service.S3ServicePort;
import com.fastfood.api.entities.Image;
import com.fastfood.api.gateways.ImageGateway;
import com.fastfood.api.gateways.ProductGateway;
import org.springframework.web.multipart.MultipartFile;

public class UploadImageUseCase {
    private ImageGateway imageGateway;

    private ProductGateway productGateway;

    private S3ServicePort s3ServicePort;

    public UploadImageUseCase(ImageGateway imageGateway,ProductGateway productGateway ,S3ServicePort s3ServicePort){
        this.imageGateway = imageGateway;
        this.productGateway = productGateway;
        this.s3ServicePort = s3ServicePort;
    }

    public static UploadImageUseCase build(ImageGateway imageGateway,ProductGateway productGateway ,S3ServicePort s3ServicePort){
        return new UploadImageUseCase(imageGateway,productGateway,s3ServicePort);
    }

    public Image run(Long idProduct, MultipartFile file) {

        var product = productGateway.findById(idProduct);

        Image image = s3ServicePort.uploadToS3(file);
        image.setProduct(product);
        return imageGateway.saveImage(image);
    }
}
