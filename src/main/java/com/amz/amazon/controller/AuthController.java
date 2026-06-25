package com.amz.amazon.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amz.amazon.dto.AuthRequestDTO;
import com.amz.amazon.dto.AuthResponseDTO;
import com.amz.amazon.dto.UserRegisterRequestDTO;
import com.amz.amazon.entity.Role;
import com.amz.amazon.entity.User;
import com.amz.amazon.repository.UserRepository;
import com.amz.amazon.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	 @Autowired
	    private UserRepository userRepository;

	    @Autowired
	    private PasswordEncoder passwordEncoder;

	    @Autowired
	    private AuthenticationManager authenticationManager;

	    @Autowired
	    private JwtService jwtService;

	    // REGISTER
	    @PostMapping("/register")
	    public String register(
	            @RequestBody UserRegisterRequestDTO request) {

	        if (userRepository.findByUsername(
	                request.getUsername()).isPresent()) {

	            return "Username already exists";
	        }

	        if (userRepository.findByEmail(
	                request.getEmail()).isPresent()) {

	            return "Email already exists";
	        }

	        User user = new User();

	        user.setUsername(request.getUsername());
	        user.setEmail(request.getEmail());
	        user.setPassword(
	                passwordEncoder.encode(
	                        request.getPassword()));

	        user.setRole(Role.USER);
	        user.setCreatedAt(LocalDateTime.now());

	        userRepository.save(user);

	        return "User registered successfully";
	    }

	    // LOGIN
	    @PostMapping("/login")
	    public AuthResponseDTO login(
	            @RequestBody AuthRequestDTO request) {

	        authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        request.getUsername(),
	                        request.getPassword()));

	        User user = userRepository
	                .findByUsername(request.getUsername())
	                .orElseThrow();

	        String token =
	                jwtService.generateToken(
	                        user.getUsername());

	        return new AuthResponseDTO(
	                token,
	                user.getUsername(),
	                user.getRole().name());
	    }
}
