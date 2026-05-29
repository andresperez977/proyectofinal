package com.fp.demo.controller;



import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fp.demo.domain.User;

/**
 * 
 * @author Andrés 27 may 2026
 */
@RestController
@RequestMapping("/api/users")

public class UserController {
	@GetMapping
	public String test() {
		return "hello";
  
	}
	@GetMapping("/´{id}")
	public ResponseEntity<User> getUser(@PathVariable long id) {
		System.out.println("ddddddddddddddddddddddddddddddd");
		return  ResponseEntity.ok(new  User(id));
	} 
	
	@GetMapping("/all")
	public List<User> getAllUsers() {
		List<User> users = new ArrayList<User>();
		users.add(new User(1));
		users.add(new User(2));
		return users  ;
	}
}
