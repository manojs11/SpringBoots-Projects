package com.example.demo.Service;

import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.Image;

public interface ImageService {

	void deleteImage(Long id);

	Image getImage(Long id);

	Image uploadImage(MultipartFile file);

}
