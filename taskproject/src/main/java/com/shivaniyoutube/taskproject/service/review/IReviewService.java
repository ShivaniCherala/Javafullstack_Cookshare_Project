package com.shivaniyoutube.taskproject.service.review;

import com.shivaniyoutube.taskproject.request.ReviewRequest;

public interface IReviewService {
	
	void addReview(Long recipeId, ReviewRequest request);
	void deleteReview(Long recipeId, Long reviewId);
	int getTotalReviews(Long recipeId);

}
