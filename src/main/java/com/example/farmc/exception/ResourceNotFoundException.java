package com.example.farmc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {
    
    // 1. ADD OR VERIFY THIS CONSTRUCTOR (MANDATORY FIX)
    public ResourceNotFoundException(String message) {
        super(message); // Passes the message to the parent RuntimeException
    }

    // 2. You may also need the no-argument constructor, depending on your code
    public ResourceNotFoundException() {
        super();
    }
    
    // You can also add a constructor for the root cause exception if needed
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}