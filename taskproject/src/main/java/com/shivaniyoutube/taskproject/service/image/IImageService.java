package com.shivaniyoutube.taskproject.service.image;

import org.springframework.web.multipart.MultipartFile;

import com.shivaniyoutube.taskproject.dto.ImageDto;
import com.shivaniyoutube.taskproject.model.Image;

public interface IImageService {
	
	Image getImageById(Long imageId);
	void deleteImage(Long imageId);
	void updateImage(MultipartFile file, Long imageId);
	ImageDto saveImage(Long recipeId, MultipartFile file);

}
