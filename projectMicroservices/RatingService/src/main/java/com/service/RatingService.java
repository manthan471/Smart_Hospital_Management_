package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.RatingRepository;
import com.model.Rating;

@Service
public class RatingService {
	
	@Autowired
	private RatingRepository ratingrepo;
	
	public void addRating(Rating rating) {
		ratingrepo.save(rating);
		
	}
	
	public List<Rating> getAllRatings(){
		return ratingrepo.findAll();
		
	}
	
	//get all ratings by user id
	
	public List<Rating> getRatingByUser(String userId){
		return ratingrepo.findByUserId(userId);
		
	}
	
	
	
	//get all ratings by hotel id
	public List<Rating> getRatingByHotel(String hotelId){
		return ratingrepo.findByHotelId(hotelId);
		
	}
	

}
