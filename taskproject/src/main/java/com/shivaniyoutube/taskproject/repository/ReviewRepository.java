package com.shivaniyoutube.taskproject.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivaniyoutube.taskproject.model.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

	int countAllByRecipeId(Long recipeId);
	
	Optional<Review> findByRecipeIdAndUserId(Long recipeId, Long id);
	
	List<Review> findAllByRecipeId(Long id);

}
