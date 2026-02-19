package com.fitness.userservice.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;

import jakarta.validation.Valid;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepo;

	public UserResponse register(@Valid RegisterRequest request) {
		
		if(userRepo.existsByEmail(request.getEmail())){
			throw new RuntimeException("Email Already Exists");
		}
		
		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		user.setFirstname(request.getFirstName());
		user.setLastname(request.getLastName());
		
		User savedUser = userRepo.save(user);
		
		UserResponse userRes = new UserResponse();
		userRes.setId(savedUser.getId());
		userRes.setEmail(savedUser.getEmail());
		userRes.setPassword(savedUser.getPassword());
		userRes.setFirstname(savedUser.getFirstname());
		userRes.setLastname(savedUser.getLastname());
		userRes.setCreatedAt(savedUser.getCreatedAt());
		userRes.setUpdatedAt(savedUser.getUpdatedAt());
		
		return userRes;
	}

	public UserResponse getUserProfile(String userId) {
		
		User savedUser = userRepo.findById(userId).orElseThrow(()->new RuntimeException("User doesnt exists"));
		UserResponse userRes = new UserResponse();
		userRes.setId(savedUser.getId());
		userRes.setEmail(savedUser.getEmail());
		userRes.setPassword(savedUser.getPassword());
		userRes.setFirstname(savedUser.getFirstname());
		userRes.setLastname(savedUser.getLastname());
		userRes.setCreatedAt(savedUser.getCreatedAt());
		userRes.setUpdatedAt(savedUser.getUpdatedAt());
		return userRes;
	}

}
