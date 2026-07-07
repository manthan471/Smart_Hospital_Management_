package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Producer {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	int id;
	String content;
	String sender;
	public Producer() {
		super();
	}
	public Producer(int id, String content, String sender) {
		super();
		this.id = id;
		this.content = content;
		this.sender = sender;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getSender() {
		return sender;
	}
	public void setSender(String sender) {
		this.sender = sender;
	}
	
	

}
