package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.Hotel;
import com.service.HotelService;

@RestController
public class HotelController {
	@Autowired
	private HotelService hotelService;
	
	
	@PostMapping("/hotel/add")
	public void addHotel(@RequestBody Hotel hotel) {
		
		hotelService.addHotel(hotel);
		
	}
	
	@GetMapping("/hotel/getAll")
	public List<Hotel> getHotel() {
		return hotelService.getAllHotel();
		
	}
	
	@GetMapping("/hotel/{id}")
	public Hotel getById(@PathVariable String id) {
		return hotelService.getById(id);
		
	}

}
