package com.shivaniyoutube.taskproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivaniyoutube.taskproject.model.Recipe;

public interface RecipeRepository extends JpaRepository<Recipe, Long>{

}
