package com.shivaniyoutube.taskproject.service.like;

import org.springframework.stereotype.Service;

import com.shivaniyoutube.taskproject.model.Like;
import com.shivaniyoutube.taskproject.model.Recipe;
import com.shivaniyoutube.taskproject.repository.LikeRepository;
import com.shivaniyoutube.taskproject.repository.RecipeRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LikeService implements ILikeService{
	
	private final LikeRepository likeRepository;
	private final RecipeRepository recipeRepository;

	@Override
	public int likeRecipe(Long recipeId) {
		// TODO Auto-generated method stub
		return recipeRepository.findById(recipeId).map(recipe -> {
			if(!likeRepository.existsByRecipeId(recipe.getId())) {
				Like like = new Like(recipe);
				likeRepository.save(like);
			}
			recipe.setLikeCount(recipe.getLikeCount()+1);
			return recipeRepository.save(recipe).getLikeCount();
		}).orElseThrow(()->new EntityNotFoundException("recipe not found!"));
				
	}
	@Override
	public int unLikeRecipe(Long recipeId) {
		// TODO Auto-generated method stub
		return likeRepository.findFirstByRecipeId(recipeId).map(like ->{
			Recipe recipe = recipeRepository.findById(recipeId).orElseThrow();
			if(recipe.getLikeCount() >0) {
				recipe.setLikeCount(recipe.getLikeCount() - 1);
				recipeRepository.save(recipe);
			}else {
				throw new IllegalArgumentException("Like is already zero");
			}
			return recipe.getLikeCount();
		}).orElseThrow(()-> new EntityNotFoundException("No likes for this recipe"));
	}

	@Override
	public Long getLikesCount(Long recipeId) {
		// TODO Auto-generated method stub
		return recipeRepository.findById(recipeId)
				.map(recipe -> likeRepository.countByRecipeId(recipe.getId())).orElse(0L);
	}
	
	

}
