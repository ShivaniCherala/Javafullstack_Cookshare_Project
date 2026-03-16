package com.shivaniyoutube.taskproject.request;

import com.shivaniyoutube.taskproject.model.Recipe;
import com.shivaniyoutube.taskproject.model.User;

import lombok.Data;

@Data
public class CreateRecipeRequest {
	
	private Recipe recipe;
	private User user;

}
