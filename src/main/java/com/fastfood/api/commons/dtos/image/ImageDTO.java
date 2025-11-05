package com.fastfood.api.commons.dtos.image;

import com.fastfood.api.commons.dtos.product.ProductDTO;
import com.fastfood.api.entities.Image;
import com.fastfood.api.entities.Product;

public record ImageDTO(
        Long id,
        String linkImage,
        String keyImage,
        Product product) {

    public Image toEntity(){
        return new Image(id, linkImage, keyImage, product);
    }

    public static ImageDTO fromImage(Image image){
        return new ImageDTO(image.getId(), image.getLinkImage(), image.getKeyImage(), image.getProduct());
    }

}
