package com.fastfood.api.web.controller;

import com.fastfood.api.commons.interfaces.DataSource;
import com.fastfood.api.commons.interfaces.service.S3ServicePort;
import com.fastfood.api.controllers.ImageController;
import com.fastfood.api.infrastructure.mappers.ImageMapper;
import com.fastfood.api.entities.Image;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "Image", description = "Operations about product image")
@RestController
@RequestMapping("/api/images")
public class ImageControllerAPI {

    private final ImageController imageController;


    public ImageControllerAPI(DataSource dataSource,S3ServicePort s3ServicePort){
        this.imageController = new ImageController(dataSource,s3ServicePort);
    }


    @Autowired
    private ImageMapper imageMapper;

    @Operation(summary = "Upload an image", description = "Upload an image of the product.")
    @ApiResponse(responseCode = "201", description = "Created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Image.class)))
    @PostMapping("/product/{idProduct}")
    public ResponseEntity<?> uploadImage(@PathVariable("idProduct") Long idProduct,
                                         @RequestParam("file") MultipartFile file) {

        Image image = imageController.uploadImage(idProduct, file);
        return ResponseEntity.ok(image);
    }

    @Operation(summary = "Returns images", description = "Return a paginated list of product images by IdProduct.")
    @ApiResponse(responseCode = "200", description = "Ok", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Page.class)))
    @GetMapping("/product/{idProduct}")
    public ResponseEntity<Page<Image>> listImages(@PageableDefault(page = 0, size = 20, sort = "id", direction = Sort.Direction.DESC) Pageable pageable,
                                                          @PathVariable("idProduct") Long idProduct) {
        return ResponseEntity.ok().body(imageController.listImages(idProduct, pageable));
    }

    @Operation(summary = "Deletes an image", description = "Delete an existing product image by Id.")
    @ApiResponse(responseCode = "204", description = "No Content")
    @DeleteMapping("/{idImage}")
    public ResponseEntity<Void> deleteImageProduct(@PathVariable Long idImage) {
        imageController.deleteImageProduct(idImage);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

}
