package com.example.farmc.auth.dto;

import lombok.Data; // <--- THIS IS CRITICAL
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data // <--- THIS IS CRITICAL
public class SignUpRequest {
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank @Email
    private String email; 

    @NotBlank
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    
    private String role = "BUYER"; 
}