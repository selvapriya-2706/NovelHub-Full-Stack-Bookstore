package com.example.book_store.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.book_store.dto.LoginDto;
import com.example.book_store.model.User;
import com.example.book_store.service.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService uService;
	
	@GetMapping("/api/user")
	public List<User> apiForGetAllUser()
	{
		return uService.getAllUsers();
	}
	
	@GetMapping("/api/user/{id}")
	public Optional<User> apiForGetUderById(@PathVariable String id)
	{
		Optional<User> opt=uService.searchUser(id);
		if(opt.isEmpty())
			return Optional.ofNullable(new User());
		return opt;
	}
	
	@PostMapping("/api/user")
	public User apiForAddUser(@RequestBody User user)
	{
		Optional<User> opt =uService.searchUser(user.getUsername());
		if(opt.isEmpty())
			return uService.addNewUser(user);
		return new User();
	}
	
	@PutMapping("/api/user/{id}")
	public User apiForEditUser(@PathVariable String id,@RequestBody User user)
	{
		Optional<User> opt=uService.searchUser(id);
		if(opt.isPresent())
			return uService.addNewUser(user);
		return new User();
	}
	
	@DeleteMapping("/api/user/{id}")
	public Optional<User> apiForDeleteUser(@PathVariable String id)
	{
		Optional<User> opt=uService.searchUser(id);
		if(opt.isPresent()) {
			uService.deleteUser(id);
			return opt;
		}
		return opt;
	}
	
	//localhost:8080/api/users/login{"username": "Priya","password":"Priya@27"}
	@PostMapping("/api/users/login")
	public Optional<User> apiforLogin(@RequestBody LoginDto loginDto)
	{
		return uService.login(loginDto.getUsername(), loginDto.getPassword());
	}
}
