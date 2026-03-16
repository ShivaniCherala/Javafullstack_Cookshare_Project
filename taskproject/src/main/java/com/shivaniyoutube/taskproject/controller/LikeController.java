package com.shivaniyoutube.taskproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivaniyoutube.taskproject.service.like.ILikeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping("/api/likes")
@RestController
public class LikeController {
	
	private final ILikeService likeService;
	
	@PostMapping("/recipe/{recipeId}/like")
	public ResponseEntity<Integer> likeRecipe(@PathVariable Long recipeId){
		int like = likeService.likeRecipe(recipeId);
		return ResponseEntity.ok(like);
	}
	
	@PutMapping("/recipe/{recipeId}/unLike")
	public ResponseEntity<Integer> unLikeRecipe(@PathVariable Long recipeId){
		int like = likeService.unLikeRecipe(recipeId);
		return ResponseEntity.ok(like);
	}
	
	@GetMapping("/recipe/{recipeId}/like-count")
	public ResponseEntity<Long> getLikesCount(@PathVariable Long recipeId){
		Long count = likeService.getLikesCount(recipeId);
		return ResponseEntity.ok(count);
	}

}
