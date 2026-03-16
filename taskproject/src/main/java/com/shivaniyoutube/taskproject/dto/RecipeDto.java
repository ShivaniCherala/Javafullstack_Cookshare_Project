package com.shivaniyoutube.taskproject.dto;

import java.util.List;

import com.shivaniyoutube.taskproject.model.User;

import lombok.Data;

@Data
public class RecipeDto {
	
	private Long id;
	private String title;
	private String instruction;
	private String prepTime;
	private String cookTime;
	private String category;
	private String description;
	private List<String> ingredients;
	private String cuisine;
	private ImageDto imageDto;
	private Long likecount;
	private double averageRating;
	private int totalRatecount;
	private UserDto user;
	private List<ReviewDto> reviews;

}
