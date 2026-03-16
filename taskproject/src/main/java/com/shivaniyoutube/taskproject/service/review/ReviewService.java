package com.shivaniyoutube.taskproject.service.review;

import org.springframework.stereotype.Service;

import com.shivaniyoutube.taskproject.model.Recipe;
import com.shivaniyoutube.taskproject.model.Review;
import com.shivaniyoutube.taskproject.model.User;
import com.shivaniyoutube.taskproject.repository.RecipeRepository;
import com.shivaniyoutube.taskproject.repository.ReviewRepository;
import com.shivaniyoutube.taskproject.repository.UserRepository;
import com.shivaniyoutube.taskproject.request.ReviewRequest;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ReviewService implements IReviewService {

	private final ReviewRepository reviewRepository;
	private final RecipeRepository recipeRepository;
	private final UserRepository userRepository;
	
	@Override
	public void addReview(Long recipeId, ReviewRequest request) {
		// TODO Auto-generated method stub
		Recipe recipe = recipeRepository.findById(recipeId)
				.orElseThrow(()-> new EntityNotFoundException("Recipe not found"));
		User user = userRepository.findById(request.getUserId())
				.orElseThrow(()-> new EntityNotFoundException("User not found"));
		
		reviewRepository.findByRecipeIdAndUserId(recipeId, user.getId())
		.ifPresentOrElse(existingReview -> updateReview(existingReview, request),
				()->createNewReview(request,recipe));
		
		double averageRating = recipe.calculateAverageRatings();
		recipe.setAverageRating(averageRating);
		int totalRateCount = getTotalReviews(recipeId);
		recipe.setTotalRatecount(totalRateCount);
		recipeRepository.save(recipe);
	}
	
	private void updateReview(Review existingReview, ReviewRequest request) {
		existingReview.setStars(request.getStars());
		existingReview.setFeedBack(request.getFeedBack());
		reviewRepository.save(existingReview);
	}
	
	private void createNewReview(ReviewRequest request, Recipe recipe) {
		User user = userRepository.findById(request.getUserId())
				.orElseThrow(()-> new EntityNotFoundException("User not found"));
		Review newReview = new Review();
		newReview.setUser(user);
		newReview.setStars(request.getStars());
		newReview.setFeedBack(request.getFeedBack());
		newReview.setRecipe(recipe);
		newReview.setUser(user);
		reviewRepository.save(newReview);
	}

	@Override
	public void deleteReview(Long recipeId, Long reviewId) {
		// TODO Auto-generated method stub
		reviewRepository.findById(reviewId).ifPresentOrElse(review -> {
			Recipe recipe = recipeRepository.findById(recipeId)
					.orElseThrow(()-> new EntityNotFoundException("Recipe not found"));
			
			recipe.getReviews().remove(review);
			recipeRepository.save(recipe);
			
			reviewRepository.delete(review);
			
		}, ()->{
			throw new EntityNotFoundException("Review not found!");
		});
		
	}

	@Override
	public int getTotalReviews(Long recipeId) {
		// TODO Auto-generated method stub
		
		return reviewRepository.countAllByRecipeId(recipeId);
		
	}

}
