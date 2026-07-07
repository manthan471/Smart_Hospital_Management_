package com.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.dao.UserRepository;
import com.exception.UserNotFoundException;
import com.model.Hotel;
import com.model.Rating;
import com.model.User;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;


@Service
public class UserService {
	
	@Autowired
	private UserRepository userrepo;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private HotelService hotelService;
	
	
	private Logger logger = LoggerFactory.getLogger(UserService.class);
	
	
	
	public void addUser(User user) {
		userrepo.save(user);
		}
	
	public List<User> getAllUser(){
		return userrepo.findAll();
		
	}
	
//	  @CircuitBreaker(name="ratingHotelBreaker",fallbackMethod="ratingHotelFallBack")
//	@Retry(name="ratingHotelBreaker",fallbackMethod="ratingHotelFallBack")
	@RateLimiter(name = "ratingLimiter", fallbackMethod = "ratingHotelFallBack")
	public User getById(String id) {
		
		User user =  userrepo.findById(id).orElseThrow(()->new UserNotFoundException("use has not been found of this: "+id+" id"));
		//http://localhost:8083/rating/user/6ba446a2-22c8-45bb-822a-0e7f6b608a61
		Rating[] ratingsOfUser =restTemplate.getForObject("http://RATING-SERVICE/rating/user/"+user.getId(),Rating[].class);
		logger.info("{} ",ratingsOfUser);
		
		List<Rating> ratings = Arrays.stream(ratingsOfUser).toList();
		
		List<Rating> ratingList = ratings.stream().map(rating->{
			
//			ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotel/"+rating.getHotelId(),Hotel.class);
			Hotel hotel = hotelService.getHotelById(rating.getHotelId());
			
			
			rating.setHotel(hotel);
			System.out.println("METHOD HIT");
			
			return rating;
			
		}).collect(Collectors.toList());
		
		user.setRatings(ratingList);
		
		
		
		
		return user;
		
	}
	  public User ratingHotelFallBack(String id,  Throwable ex ) {

	    	System.out.println("Other service is down: " + ex.getMessage());

	    	User user = new User();
	    	user.setId(id);
	    	user.setName("Service Unavailable");
	    	user.setEmail("N/A");

	    	return user;

	    	}

}
