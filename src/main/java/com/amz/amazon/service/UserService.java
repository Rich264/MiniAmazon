package com.amz.amazon.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amz.amazon.entity.User;
import com.amz.amazon.exception.UserAlreadyExistsException;
import com.amz.amazon.repository.UserRepository;

@Service
public class UserService {

	 @Autowired
	    private UserRepository userRepository;

	    // Create User
	    public User createUser(User user) {

	        if(userRepository.findByEmail(user.getEmail()).isPresent()) {
	            throw new UserAlreadyExistsException(
	                    "User already exists with email: "
	                    + user.getEmail());
	        }

	        user.setCreatedAt(LocalDateTime.now());

	        return userRepository.save(user);
	    }

	    // Get User By Id
	    public User getUserById(Long id) {

	        return userRepository.findById(id)
	                .orElseThrow(() ->
	                        new RuntimeException(
	                                "User not found"));
	    }

	    // Get User By Username
	    public User getUserByUsername(
	            String username) {

	        return userRepository.findByUsername(username)
	                .orElseThrow(() ->
	                        new RuntimeException(
	                                "User not found"));
	    }

	    // Get All Users
	    public List<User> getAllUsers() {

	        return userRepository.findAll();
	    }

	    // Update User
	    public User updateUser(
	            Long id,
	            User updatedUser) {

	        User user = userRepository.findById(id)
	                .orElseThrow(() ->
	                        new RuntimeException(
	                                "User not found"));

	        user.setUsername(updatedUser.getUsername());
	        user.setEmail(updatedUser.getEmail());

	        return userRepository.save(user);
	    }

	    // Delete User
	    public void deleteUser(Long id) {

	        User user = userRepository.findById(id)
	                .orElseThrow(() ->
	                        new RuntimeException(
	                                "User not found"));

	        userRepository.delete(user);
	    }
	
}
