package com.example.book_store.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.book_store.model.User;

public interface UserRepository extends JpaRepository<User, String>{

	Optional<User> findByUsernameAndPassword(String uname, String pwd);
}
