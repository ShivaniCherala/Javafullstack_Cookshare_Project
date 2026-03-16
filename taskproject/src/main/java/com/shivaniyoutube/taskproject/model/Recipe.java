package com.shivaniyoutube.taskproject.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Recipe {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String instruction;
	private String prepTime;
	private String cookTime;
	private String category;
	private String description;
	private String cuisine;
	
	private int likeCount;
	private double averageRating;
	private int totalRatecount;
	
	@ElementCollection
	@CollectionTable(name = "recipe_ingredients", joinColumns = @JoinColumn(name ="recipe_id"))
	@Column(name = "ingredient")
	private List<String> ingredients;
	
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL)
	private List<Review> reviews = new ArrayList<>();
	
	@OneToOne(mappedBy = "recipe", cascade = CascadeType.ALL)
	private Image image;
	
	public double calculateAverageRatings() {
		return reviews.stream().mapToInt(Review :: getStars).average().orElse(0.0);
	}

}
