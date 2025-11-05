package com.fastfood.api.commons.interfaces.service;

import com.fastfood.api.entities.Image;
import org.springframework.web.multipart.MultipartFile;

public interface S3ServicePort {
    Image uploadToS3(MultipartFile file);
    void deleteFileS3(String key);
}
