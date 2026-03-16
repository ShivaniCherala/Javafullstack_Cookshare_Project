package com.shivaniyoutube.taskproject.controller;

import java.util.List;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivaniyoutube.taskproject.dto.RecipeDto;
import com.shivaniyoutube.taskproject.model.Recipe;
import com.shivaniyoutube.taskproject.request.CreateRecipeRequest;
import com.shivaniyoutube.taskproject.request.RecipeUpdateRequest;
import com.shivaniyoutube.taskproject.service.recipe.IRecipeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/recipes")
public class RecipeController {
	
	private final IRecipeService recipeService;
	
	@PostMapping
	public ResponseEntity<RecipeDto> createRecipe(@RequestBody CreateRecipeRequest request){
		Recipe recipe = recipeService.createRecipe(request);
		return ResponseEntity.ok(recipeService.convertToDto(recipe));
	}
	
	@GetMapping
	public ResponseEntity<List<RecipeDto>> getAllRecipes(){
		List<Recipe> recipes = recipeService.getAllRecipes();
		List<RecipeDto> recipeDto = recipeService.getConvertedRecipes(recipes);
		return ResponseEntity.ok(recipeDto);
	}
	
	@GetMapping("/{recipeId}/recipe")
	public ResponseEntity<RecipeDto> getRecipeById(@PathVariable Long recipeId){
		RecipeDto recipe = recipeService.convertToDto(recipeService.getRecipeById(recipeId));
		return ResponseEntity.ok(recipe);
		
	}
	
	@PutMapping("/{recipeId}/update")
	public ResponseEntity<RecipeDto> updateRecipe(@PathVariable Long recipeId, @RequestBody RecipeUpdateRequest request){
		Recipe updatedRecipe = recipeService.updateRecipe(request, recipeId);
		RecipeDto recipeDto = recipeService.convertToDto(updatedRecipe);
		return ResponseEntity.ok(recipeDto);
	}
	
	@DeleteMapping("/{recipeId}/delete")
	public ResponseEntity<Void> deleteRecipe(@PathVariable Long recipeId){
		recipeService.deleteRecipe(recipeId);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/categories")
	public ResponseEntity<Set<String>> getAllCategories(){
		return ResponseEntity.ok(recipeService.getAllRecipeCategories());
	}
	
	@GetMapping("/cuisines")
	public ResponseEntity<Set<String>> getAllCuisines(){
		return ResponseEntity.ok(recipeService.getAllRecipeCuisine());
	}
	
	
	

}
