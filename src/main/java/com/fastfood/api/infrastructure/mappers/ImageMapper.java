package com.fastfood.api.infrastructure.mappers;

import com.fastfood.api.commons.dtos.image.ImageDTO;
import com.fastfood.api.entities.Image;
import com.fastfood.api.infrastructure.persistence.entities.ImageEntity;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ImageMapper {
    Image imageEntityToImage(ImageEntity imageEntity);

    ImageEntity imageToImageEntity(Image image);

    List<Image> imageEntitiesToImages(List<ImageEntity> imageEntities);

    ImageDTO imageEntityToImageDTO(ImageEntity imageEntity);

    ImageEntity imageDTOToImageEntity(ImageDTO image);

    List<ImageDTO> imageEntitiesToImageDTOs(List<ImageEntity> content);
}