package com.model;

public class Hotel {
	
	private String id;
	private String name;
	private String city;
	private String about;
	public Hotel() {
		super();
	}
	public Hotel(String id, String name, String city, String about) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.about = about;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getAbout() {
		return about;
	}
	public void setAbout(String about) {
		this.about = about;
	}
	
	

}
