package com.shivaniyoutube.taskproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivaniyoutube.taskproject.model.Image;

public interface ImageRepository extends JpaRepository<Image, Long>{

	Image findByRecipeId(Long recipeId);

}
