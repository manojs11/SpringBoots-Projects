package com.example.demo.ServiceImpl;

import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.Image;
import com.example.demo.Repository.ImageRepository;
import com.example.demo.Service.ImageService;

@Service
public class ImageServiceImpl implements ImageService {
	
	private final ImageRepository imageRepository;
	
	public ImageServiceImpl(ImageRepository imageRepository) {
		this.imageRepository=imageRepository;
	}
	
	@Override
	public Image uploadImage(MultipartFile file)
	{
		try {
			Image image =new Image();
			
			image.setFileName(file.getOriginalFilename());
			image.setContentType(file.getContentType());
			image.setData(file.getBytes());
			
			return imageRepository.save(image);
		}
		catch(IOException e){
			throw  new RuntimeException("Failed to upload image", e);
		}
		
	}
	
	@Override
    public Image getImage(Long id) {

        return imageRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Image not found"));
    }

    @Override
    public void deleteImage(Long id) {

        if (!imageRepository.existsById(id)) {
            throw new RuntimeException("Image not found");
        }

        imageRepository.deleteById(id);
    }

}
