package com.shivaniyoutube.taskproject.service.image;

import java.io.IOException;
import java.sql.SQLException;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.shivaniyoutube.taskproject.dto.ImageDto;
import com.shivaniyoutube.taskproject.model.Image;
import com.shivaniyoutube.taskproject.model.Recipe;
import com.shivaniyoutube.taskproject.repository.ImageRepository;
import com.shivaniyoutube.taskproject.service.recipe.IRecipeService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ImageService implements IImageService{
	
	private final ImageRepository imageRepository;
	private final IRecipeService recipeService;

	@Override
	public Image getImageById(Long imageId) {
		// TODO Auto-generated method stub
		
		return imageRepository.findById(imageId).orElseThrow(()->new EntityNotFoundException("Image not found"));
	}

	@Override
	public void deleteImage(Long imageId) {
		// TODO Auto-generated method stub
		imageRepository.findById(imageId).ifPresentOrElse(imageRepository::delete,
				()->{ throw new EntityNotFoundException("Image not found");
				});
	}

	@Override
	public void updateImage(MultipartFile file, Long imageId) {
		// TODO Auto-generated method stub
		Image image = getImageById(imageId);
		try {
			image.setFileName(file.getOriginalFilename());
			image.setFileType(file.getContentType());
			image.setImage(new SerialBlob(file.getBytes()));
			imageRepository.save(image);
		}catch(IOException | SQLException e) {
			throw new RuntimeException(e.getMessage());
		}
		
	}

	@Override
	public ImageDto saveImage(Long recipeId, MultipartFile file) {
		// TODO Auto-generated method stub
		Recipe recipe = recipeService.getRecipeById(recipeId);
		
		try {
		Image image = new Image();
		image.setFileName(file.getOriginalFilename());
		image.setFileType(file.getContentType());
		image.setImage(new SerialBlob(file.getBytes()));
		image.setRecipe(recipe);
		
		
		String buildDownloadUrl = "/api/images/image/download/";
		String downloadUrl = buildDownloadUrl+image.getId();
		image.setDownloadUrl(downloadUrl);
		
		
		Image savedImage = imageRepository.save(image);
		savedImage.setDownloadUrl(buildDownloadUrl + savedImage.getId());
		imageRepository.save(savedImage);
		
		
		ImageDto imageDto = new ImageDto();
		imageDto.setId(savedImage.getId());
		imageDto.setFileName(savedImage.getFileName());
		imageDto.setDownloadurl(savedImage.getDownloadUrl());
		return imageDto;
		}catch(SQLException | IOException e) {
			throw new RuntimeException(e.getMessage());
		}
	}

}
