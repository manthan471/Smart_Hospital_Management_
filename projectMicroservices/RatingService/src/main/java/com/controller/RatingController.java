package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.Rating;
import com.service.RatingService;

@RestController
public class RatingController {
	
	@Autowired
	RatingService ratingrepo;
	
	@PostMapping("/rating/add")
	public void addRatings(@RequestBody Rating rating) {
		ratingrepo.addRating(rating);
	}
	
	@GetMapping("/rating/getAll")
	public List<Rating> getAll(){
		return ratingrepo.getAllRatings();
		
	}
	
	@GetMapping("/rating/user/{userId}")
	public List<Rating> getRatingByUserId(@PathVariable String userId){
	return 	ratingrepo.getRatingByUser(userId);
		
	}
	
	@GetMapping("/rating/hotel/{hotelId}")
	public List<Rating> getRatingByHotelId(@PathVariable String hotelId){
		return ratingrepo.getRatingByHotel(hotelId);
		
	}
	

}
