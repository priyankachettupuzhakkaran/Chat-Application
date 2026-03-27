package com.priyanka.wasup.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ChatRoom {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String type;
	public ChatRoom(String type) {
		super();
		
		this.type = type;
	}
	public ChatRoom() {
		super();
	}
	public int getId() {
		return id;
	}
	public String getType() {
		return type;
	}
	
}
