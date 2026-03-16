package com.shivaniyoutube.taskproject.service.recipe;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.shivaniyoutube.taskproject.dto.ImageDto;
import com.shivaniyoutube.taskproject.dto.RecipeDto;
import com.shivaniyoutube.taskproject.dto.ReviewDto;
import com.shivaniyoutube.taskproject.dto.UserDto;
import com.shivaniyoutube.taskproject.model.Image;
import com.shivaniyoutube.taskproject.model.Recipe;
import com.shivaniyoutube.taskproject.model.Review;
import com.shivaniyoutube.taskproject.model.User;
import com.shivaniyoutube.taskproject.repository.ImageRepository;
import com.shivaniyoutube.taskproject.repository.RecipeRepository;
import com.shivaniyoutube.taskproject.repository.ReviewRepository;
import com.shivaniyoutube.taskproject.repository.UserRepository;
import com.shivaniyoutube.taskproject.request.CreateRecipeRequest;
import com.shivaniyoutube.taskproject.request.RecipeUpdateRequest;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class RecipeService implements IRecipeService{
	
	private final RecipeRepository recipeRepository;
	
	private final UserRepository userRepository;
	
	private final ImageRepository imageRepository;
	
	private final ReviewRepository reviewRepository;
	
	private final ModelMapper modelMapper;

	@Override
	public Recipe createRecipe(CreateRecipeRequest request) {
		// TODO Auto-generated method stub
		if(request == null || request.getUser()==null) {
			throw new IllegalArgumentException("invalid request");
		}
		
		User user = Optional.ofNullable(userRepository.findByUsername(request.getUser().getUsername()))
				.map(existingUser->{
					existingUser.getRecipe().add(request.getRecipe());
					return existingUser;
				}).orElseGet(()->{
					User newUser = new User(request.getUser().getUsername());
					userRepository.save(newUser);
					return newUser;
				});
		Recipe recipe = IRecipeService.createRecipe(request, user);
		return recipeRepository.save(recipe);
	}

	@Override
	public List<Recipe> getAllRecipes() {
		// TODO Auto-generated method stub
		return recipeRepository.findAll();
	}

	@Override
	public Recipe getRecipeById(Long id) {
		// TODO Auto-generated method stub
		return recipeRepository.findById(id).orElseThrow(()->new EntityNotFoundException("recipe not found"));
	}

	@Override
	public Recipe updateRecipe(RecipeUpdateRequest request, Long recipeId) {
		// TODO Auto-generated method stub
		Recipe recipe = getRecipeById(recipeId);
		Recipe theRecipe = IRecipeService.updateRecipe(recipe, request);
		return recipeRepository.save(theRecipe);
	}

	@Override
	public void deleteRecipe(Long recipeId) {
		// TODO Auto-generated method stub
		recipeRepository.deleteById(recipeId);
		
	}

	@Override
	public Set<String> getAllRecipeCategories() {
		// TODO Auto-generated method stub
		return recipeRepository.findAll().stream().map(Recipe :: getCategory).collect(Collectors.toSet());
	}

	@Override
	public Set<String> getAllRecipeCuisine() {
		// TODO Auto-generated method stub
		return recipeRepository.findAll().stream().map(Recipe :: getCuisine).collect(Collectors.toSet());
	}
	
	@Override
	public List<RecipeDto> getConvertedRecipes(List<Recipe> recipes){
		return recipes.stream().map(this :: convertToDto).toList();
	}
	
	@Override
	public RecipeDto convertToDto(Recipe recipe) {
		
		RecipeDto recipeDto = modelMapper.map(recipe, RecipeDto.class);
		UserDto userDto = modelMapper.map(recipe.getUser(), UserDto.class);
		Optional<Image> image = Optional.ofNullable(imageRepository.findByRecipeId(recipe.getId()));
		image.map(img ->modelMapper.map(img, ImageDto.class)).ifPresent(recipeDto :: setImageDto);
		
		List<ReviewDto> reviews = reviewRepository.findAllByRecipeId(recipe.getId())
				.stream()
				.map(review->modelMapper.map(review, ReviewDto.class)).toList();
	
		
		
		
		recipeDto.setTotalRatecount(recipe.getTotalRatecount());
		recipeDto.setAverageRating(recipe.calculateAverageRatings());
		
		
		recipeDto.setUser(userDto);
		recipeDto.setReviews(reviews);
		return recipeDto;
	}

}
