package com.priyanka.wasup.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.priyanka.wasup.Entity.User;
import com.priyanka.wasup.Exception.UserAlreadyExistsException;
import com.priyanka.wasup.Repo.UserRepo;
import com.priyanka.wasup.dto.ApiResponse;
import com.priyanka.wasup.dto.LoginRequest;
import com.priyanka.wasup.dto.RegisterRequest;
import com.priyanka.wasup.dto.RegisterResponse;
@Service
public class UserService {
	@Autowired
	private UserRepo repo;
//	@Autowired 
//	private BCryptPasswordEncoder encoder;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private AuthenticationManager authManager;
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	public RegisterResponse register(RegisterRequest req) {
		User user = new User();
		user.setUsername(req.getUsername());
		user.setPassword(encoder.encode(req.getPassword()));
		User existingUser = repo.findByUsername(req.getUsername());
		if(existingUser != null) {
			throw new UserAlreadyExistsException("user is alreday existing try logging in");
		}
		User savedUser =  repo.save(user);
		RegisterResponse response = new RegisterResponse(savedUser.getId(), savedUser.getUsername());
		return response;
		
	}
	public String login(LoginRequest req) {
		
		Authentication authentication  = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
		if(authentication.isAuthenticated()) {
			return jwtService.generateToken(req.getUsername());
		}
		return "fail";
		
	}
	
}
