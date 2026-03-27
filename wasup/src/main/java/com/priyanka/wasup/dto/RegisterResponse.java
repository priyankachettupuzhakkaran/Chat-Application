package com.priyanka.wasup.dto;

public class RegisterResponse {
	private int id;
	private String username;
	public RegisterResponse(int id, String username) {
		super();
		this.id = id;
		this.username = username;
	}
	public int getId() {
		return id;
	}
	public String getUsername() {
		return username;
	}
	
}
