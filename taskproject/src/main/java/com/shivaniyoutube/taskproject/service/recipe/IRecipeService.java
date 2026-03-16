package com.shivaniyoutube.taskproject.service.recipe;

import java.util.List;
import java.util.Set;

import com.shivaniyoutube.taskproject.dto.RecipeDto;
import com.shivaniyoutube.taskproject.model.Recipe;
import com.shivaniyoutube.taskproject.model.User;
import com.shivaniyoutube.taskproject.request.CreateRecipeRequest;
import com.shivaniyoutube.taskproject.request.RecipeUpdateRequest;

public interface IRecipeService {
	
	Recipe createRecipe(CreateRecipeRequest request);
	
	List<Recipe> getAllRecipes();
	
	Recipe getRecipeById(Long id);
	
	Recipe updateRecipe(RecipeUpdateRequest request, Long recipeId);
	
	
	void deleteRecipe(Long recipeId);
	
	Set<String> getAllRecipeCategories();
	
	Set<String> getAllRecipeCuisine();
	
	
	static Recipe createRecipe(CreateRecipeRequest request, User user){
		Recipe recipe = new Recipe();
		Recipe createRequest = request.getRecipe();
		recipe.setTitle(createRequest.getTitle());
		recipe.setCuisine(createRequest.getCuisine());
		recipe.setCategory(createRequest.getCategory());
		recipe.setInstruction(createRequest.getInstruction());
		recipe.setDescription(createRequest.getDescription());
		recipe.setPrepTime(createRequest.getPrepTime());
		recipe.setCookTime(createRequest.getCookTime());
		recipe.setIngredients(createRequest.getIngredients());
		recipe.setUser(user);
		return recipe;
		
	}
	
	static Recipe updateRecipe(Recipe existingRecipe, RecipeUpdateRequest request){
		
		existingRecipe.setTitle(request.getTitle());
		existingRecipe.setCuisine(request.getCuisine());
		existingRecipe.setCategory(request.getCategory());
		existingRecipe.setInstruction(request.getInstructions());
		existingRecipe.setDescription(request.getDescription());
		existingRecipe.setPrepTime(request.getPrepTime());
		existingRecipe.setCookTime(request.getCookTime());
		existingRecipe.setIngredients(request.getIngrediants());
		
		return existingRecipe;
		
	}

	List<RecipeDto> getConvertedRecipes(List<Recipe> recipes);

	RecipeDto convertToDto(Recipe recipe);

}
