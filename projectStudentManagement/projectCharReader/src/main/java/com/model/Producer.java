package com.model;

public class Producer {
	
	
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
	
	@Override
	public String toString() {
	    return "Producer{" +
	            "id=" + id +
	            ", content='" + content + '\'' +
	            ", sender='" + sender + '\'' +
	            '}';
	}

}
