package com.example.demo.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.Image;
import com.example.demo.Service.ImageService;

@RestController
@RequestMapping("/api/images")
@CrossOrigin(origins = "*")
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    // Upload Image
    @PostMapping("/upload")
    public ResponseEntity<?> uploadImage(
            @RequestParam("image") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Please select an image");
        }

        Image image = imageService.uploadImage(file);

        return ResponseEntity.ok(image.getId());
    }

    // Get Image
    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getImage(
            @PathVariable Long id) {

        Image image = imageService.getImage(id);

        return ResponseEntity.ok()
                .contentType(
                        MediaType.parseMediaType(
                                image.getContentType()))
                .body(image.getData());
    }

    // Delete Image
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteImage(
            @PathVariable Long id) {

        imageService.deleteImage(id);

        return ResponseEntity.ok(
                "Image deleted successfully");
    }
}