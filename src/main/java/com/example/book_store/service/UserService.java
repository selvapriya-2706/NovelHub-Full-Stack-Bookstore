package com.example.book_store.service;

import java.util.List;
import java.util.Optional;

import com.example.book_store.model.User;

public interface UserService {

	List<User> getAllUsers();
	
	Optional<User> searchUser(String id);
	
	User addNewUser(User newUser);

	void deleteUser(String id);
	
	Optional<User> login(String uname, String pwd);


}
