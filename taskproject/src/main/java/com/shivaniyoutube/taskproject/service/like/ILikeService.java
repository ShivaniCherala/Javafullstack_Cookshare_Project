package com.shivaniyoutube.taskproject.service.like;

public interface ILikeService {
	
	int likeRecipe(Long recipeId);
	int unLikeRecipe(Long recipeId);
	Long getLikesCount(Long recipeId);

}
