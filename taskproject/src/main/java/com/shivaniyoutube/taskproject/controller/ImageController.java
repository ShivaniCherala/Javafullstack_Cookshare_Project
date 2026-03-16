package com.shivaniyoutube.taskproject.controller;

import java.sql.SQLException;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.shivaniyoutube.taskproject.dto.ImageDto;
import com.shivaniyoutube.taskproject.model.Image;
import com.shivaniyoutube.taskproject.service.image.IImageService;
import com.shivaniyoutube.taskproject.service.recipe.IRecipeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/images")
public class ImageController {
	
	private final IImageService imageService;
	
	@PostMapping("/upload")
	public ResponseEntity<ImageDto> uploadImage(@RequestParam("file") MultipartFile file,
												@RequestParam("recipeId") Long recipeId){
		ImageDto savedImage = imageService.saveImage(recipeId, file);
		return ResponseEntity.ok(savedImage);
	}
	
	@PutMapping("/image/{imageId}/update")
	public ResponseEntity<String> updateImage(@PathVariable Long imageId, @RequestBody MultipartFile file){
		imageService.updateImage(file, imageId);
		return ResponseEntity.ok("Image updated successfully!");
	}
	
	@DeleteMapping("/image/{imageId}/delete")
	public ResponseEntity<String> deleteImage(@PathVariable Long imageId){
		imageService.deleteImage(imageId);
		return ResponseEntity.ok("Delete Image Success!");
	}
	
	@GetMapping("/image/download/{imageId}")
	public ResponseEntity<Resource> downloadImage(@PathVariable Long imageId) throws SQLException{
		Image image = imageService.getImageById(imageId);
		ByteArrayResource resource = new ByteArrayResource(image.getImage().getBytes(1,(int)image.getImage().length()));
		return ResponseEntity.ok()
				.contentType(MediaType.parseMediaType(image.getFileType()))
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachement; filename=\"" +image.getFileName()
				+"\"").body(resource);
		
	}

}
