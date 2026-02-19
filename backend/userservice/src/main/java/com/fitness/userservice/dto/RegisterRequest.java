package com.fitness.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

	@NotBlank(message = "This is required")
	@Email(message = " Invalid Email format")
	private String email;
	
	@NotBlank(message = "This is required")
	@Size(min = 6, message = " Min 6 characters required")
	private String password;
	private String firstName;
	private String lastName;
}
