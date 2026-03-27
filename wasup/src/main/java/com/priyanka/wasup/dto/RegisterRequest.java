package com.priyanka.wasup.dto;

import java.util.Set;

import com.priyanka.wasup.Entity.Role;

public class RegisterRequest {
	private String username;
	private String password;
//	private Set<Role> roles;
	public RegisterRequest(String username, String password) {
		super();
		this.username = username;
		this.password = password;
		
	}
	public String getUsername() {
		return username;
	}
	public String getPassword() {
		return password;
	}
	
	
}
