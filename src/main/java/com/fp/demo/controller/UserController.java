package com.fp.demo.controller;



import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fp.demo.domain.User;
import com.fp.demo.service.UserService;

/**
 * 
 * @author Andrés 27 may 2026
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {
	
	 private UserService userService;
	@GetMapping
	public String test() {
		return "hello";
  
	}
	@GetMapping("/´{id}")
	public User  getUser(@PathVariable long id) {
		System.out.println("ddddddddddddddddddddddddddddddd");
		return  userService.getUser(id);
	} 
	@PostMapping
	public User createUser(@RequestBody User user) {
		return userService.saveUser(user);
	}
	
	@GetMapping("/all")
	public List<User> getAllUsers() {
		List<User> users = new ArrayList<User>();
		users.add(new User(1));
		users.add(new User(2));
		return users ;
	}
}
