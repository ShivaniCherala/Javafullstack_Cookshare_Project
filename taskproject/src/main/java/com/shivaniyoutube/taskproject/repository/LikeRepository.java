package com.shivaniyoutube.taskproject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivaniyoutube.taskproject.model.Like;

public interface LikeRepository extends JpaRepository<Like, Long> {

	Long countByRecipeId(Long recipeId);

	boolean existsByRecipeId(Long id);

	Optional<Like> findFirstByRecipeId(Long recipeId);

}
