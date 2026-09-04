package com.booleanuk.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.booleanuk.api.exception.InputNotValidException;
import com.booleanuk.api.exception.ResourceNotFoundException;
import com.booleanuk.api.model.User;
import com.booleanuk.api.repository.UserRepository;

@Service
public class UserService{
	private final UserRepository userRepository;

	public UserService(UserRepository userRepository){
		this.userRepository = userRepository;
	}

	public List<User> getAll() {
		return this.userRepository.findAll();
	}

	public User getById(Integer id){
		Optional<User> opt = this.userRepository.findById(id);
		if(opt.isEmpty())
			throw new ResourceNotFoundException("ID: " + id + " could not be found"); // throw error

		return opt.get();
	}

	public User createUser(String email, String firstName, String lastName, String username, String phone){
		if(isBlank(email) || isBlank(firstName) || isBlank(lastName) || isBlank(username) || isBlank(phone))
			throw new InputNotValidException("All fields need to be filled in");
		
		User user = new User(email, firstName, lastName, username, phone);
		return this.userRepository.save(user);
	}


	public User updateUser(Integer id, String email, String firstName, String lastName, String username, String phone){
		Optional<User> opt = this.userRepository.findById(id);
		if(opt.isEmpty())
			throw new ResourceNotFoundException("ID: " + id + " could not be found");

		if(isBlank(email) || isBlank(firstName) || isBlank(lastName) || isBlank(username) || isBlank(phone))
			throw new InputNotValidException("All fields need to be filled in");

		User user = opt.get();
		user.setEmail(email);
		user.setFirstName(firstName);
		user.setLastName(lastName);
		user.setUsername(username);
		user.setPhone(phone);

		return this.userRepository.save(user);

	}

	public User deleteUser(Integer id){
		Optional<User> opt = this.userRepository.findById(id);
		if(opt.isEmpty())
			throw new ResourceNotFoundException("ID: " + id + " could not be found");


		User user = opt.get();
		this.userRepository.delete(user);
		return user;
	}

	private boolean isBlank(String s) {
	    return s == null || s.isBlank();
	}

}
