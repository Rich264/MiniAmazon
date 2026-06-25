package com.amz.amazon.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler{

	@ExceptionHandler(ProductNotFoundException.class)
	public  ResponseEntity<?> ProductNotFound(ProductNotFoundException ex,HttpServletRequest req)
	{
		Map<String, Object> error = new HashMap<>();
		
		error.put("timestamp", LocalDateTime.now());
		error.put("status", HttpStatus.NOT_FOUND);
		error.put("message", ex.getMessage());
		error.put("error","Not Found");
		error.put("path", req.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<?> handleUserAlreadyExists(UserAlreadyExistsException ex,HttpServletRequest req){
		
        Map<String, Object> error = new HashMap<>();
		
		error.put("timestamp", LocalDateTime.now());
		error.put("status", HttpStatus.CONFLICT);
		error.put("message", ex.getMessage());
		error.put("error","already exists");
		error.put("path", req.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}
	
	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<?> handleInvalidCredentials(InvalidCredentialsException ex,HttpServletRequest req){
		
        Map<String, Object> error = new HashMap<>();
		
		error.put("timestamp", LocalDateTime.now());
		error.put("status", HttpStatus.UNAUTHORIZED);
		error.put("message", ex.getMessage());
		error.put("error","invalid credentials");
		error.put("path", req.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
	}
	
	@ExceptionHandler(CartEmptyException.class)
	public ResponseEntity<?> handleCartEmpty(CartEmptyException ex,HttpServletRequest req){
		
        Map<String, Object> error = new HashMap<>();
		
		error.put("timestamp", LocalDateTime.now());
		error.put("status", HttpStatus.BAD_REQUEST);
		error.put("message", ex.getMessage());
		error.put("error","cart is empty");
		error.put("path", req.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleException(Exception ex,HttpServletRequest req){
		
        Map<String, Object> error = new HashMap<>();
		
		error.put("timestamp", LocalDateTime.now());
		error.put("status", HttpStatus.INTERNAL_SERVER_ERROR);
		error.put("message", ex.getMessage());
		error.put("error","something went wrong");
		error.put("path", req.getRequestURI());
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}
