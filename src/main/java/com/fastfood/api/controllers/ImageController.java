package com.fastfood.api.controllers;

import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.commons.interfaces.service.S3ServicePort;
import com.fastfood.api.entities.Image;
import com.fastfood.api.gateways.ImageGateway;
import com.fastfood.api.gateways.ProductGateway;
import com.fastfood.api.usecase.image.DeleteImageUseCase;
import com.fastfood.api.usecase.image.FindImageByIdUseCase;
import com.fastfood.api.usecase.image.ListImagesByProductUseCase;
import com.fastfood.api.usecase.image.UploadImageUseCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.web.multipart.MultipartFile;


public class ImageController {

    private final DeleteImageUseCase deleteImageUseCase;
    private final FindImageByIdUseCase findImageByIdUseCase;
    private final ListImagesByProductUseCase listImagesByProductUseCase;
    private final UploadImageUseCase uploadImageUseCase;

    public ImageController(DataSource dataSource, S3ServicePort s3ServicePort){
        ImageGateway imageGateway = ImageGateway.build(dataSource);
        ProductGateway productGateway = ProductGateway.build(dataSource);
        this.deleteImageUseCase = DeleteImageUseCase.build(imageGateway,s3ServicePort);
        this.findImageByIdUseCase = FindImageByIdUseCase.build(imageGateway);
        this.listImagesByProductUseCase = ListImagesByProductUseCase.build(imageGateway,productGateway);
        this.uploadImageUseCase = UploadImageUseCase.build(imageGateway,productGateway,s3ServicePort);

    }

    public Image uploadImage( Long idProduct, MultipartFile file) {
        Image image = uploadImageUseCase.run(idProduct, file);
        return image;
    }

    public Page<Image> listImages(Long idProduct,Pageable pageable) {
        return listImagesByProductUseCase.run(idProduct, pageable);
    }

    public void deleteImageProduct( Long idImage) {
        deleteImageUseCase.run(idImage);
    }

}
