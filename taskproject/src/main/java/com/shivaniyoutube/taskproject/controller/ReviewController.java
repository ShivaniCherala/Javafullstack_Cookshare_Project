package com.shivaniyoutube.taskproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shivaniyoutube.taskproject.request.ReviewRequest;
import com.shivaniyoutube.taskproject.service.review.IReviewService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
	
	private final IReviewService reviewService;
	
	@PostMapping("/recipe/{recipeId}/review")
	public ResponseEntity<Void> rateRecipe(@RequestBody ReviewRequest request,@PathVariable Long recipeId){
		reviewService.addReview(recipeId, request);
		return ResponseEntity.ok().build();
	}
	
	@GetMapping("/recipe/{recipeId}/totalRatings")
	public ResponseEntity<Integer> getRateCount(@PathVariable Long recipeId){
		Integer totalRatings = reviewService.getTotalReviews(recipeId);
		return ResponseEntity.ok(totalRatings);
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteRating(@RequestParam Long ratingId, @RequestParam Long recipeId){
		reviewService.deleteReview(ratingId, recipeId);
		return ResponseEntity.ok("Rating deleted successfully");
	}

}
