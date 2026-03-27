package com.priyanka.wasup.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.priyanka.wasup.Entity.User;
import com.priyanka.wasup.Service.UserService;
import com.priyanka.wasup.dto.ApiResponse;
import com.priyanka.wasup.dto.LoginRequest;
import com.priyanka.wasup.dto.RegisterRequest;
import com.priyanka.wasup.dto.RegisterResponse;
@RestController
public class AuthController {
	@Autowired
	private UserService service;

@PostMapping("/register")
public ResponseEntity<ApiResponse<RegisterResponse>> register(@RequestBody RegisterRequest req) {
	
	RegisterResponse response = service.register(req);
	return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<RegisterResponse>("created the user", response));
	
}
@PostMapping("/login")
public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest req) {
	String token = service.login(req);
	return ResponseEntity.ok(new ApiResponse<String>("login successful", token));
}

}
