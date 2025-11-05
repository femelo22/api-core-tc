package com.fastfood.api.gateways;

import com.fastfood.api.commons.dtos.image.ImageDTO;
import com.fastfood.api.commons.dtos.product.ProductDTO;

import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.entities.Image;
import com.fastfood.api.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class ImageGateway {

    private DataSource dataSource;

    private  ImageGateway(DataSource dataSource){
        this.dataSource = dataSource;
    }

    public static ImageGateway build(DataSource dataSource){
        return new ImageGateway(dataSource);
    }

    //o gateway é como um mapper, então recebe entity e retorna entity e dentro dele ele faz o mapper
    public Image saveImage(Image image){
        ImageDTO result = dataSource.saveImage(
                new ImageDTO(
                        image.getId(),
                        image.getLinkImage(),
                        image.getKeyImage(),
                        image.getProduct()));
        return result.toEntity();
    }


    public void deleteImage(Image image){
        this.dataSource.deleteImage(new ImageDTO(image.getId(),
                                                image.getLinkImage(),
                                                image.getKeyImage(),
                                                image.getProduct()));
    }

    public Page<Image> listImagesByProduct(Product product, Pageable pageable) {
        Page<ImageDTO> ImageDTOs = dataSource.listImagesByProduct( new ProductDTO(
                product.getId(),
                product.getCategory(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()), pageable);
        return ImageDTOs.map(imageDTO -> imageDTO.toEntity());
    }


    public Image findById(Long id){
        ImageDTO result = this.dataSource.findImageById(id);
        return result.toEntity();
    }
}
