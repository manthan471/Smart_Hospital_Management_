package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.HotelRepository;
import com.exception.HotelNotFoundException;
import com.model.Hotel;

@Service
public class HotelService {

	@Autowired
	private HotelRepository hotelrepo;
	
	
	public void addHotel(Hotel hotel) {
		hotelrepo.save(hotel);
		
	}
	
	public List<Hotel> getAllHotel(){
		
		return hotelrepo.findAll();
		
		
	}
	
	public Hotel getById(String id) {
		return hotelrepo.findById(id).orElseThrow(()->new HotelNotFoundException("hotel not found of this is "));
	}
	
}
