package com.fp.demo.service;

import com.fp.demo.domain.User;
import com.fp.demo.repository.UserRepository;

import jdk.jshell.spi.ExecutionControl.UserException;

public class UserServiceImpl  implements UserService{

	
	private UserRepository userRepository;
	
	@Override
	public User getUser(long id) {
		// TODO Auto-generated method stub
		return userRepository.findById(id).get();
	}

	@Override
	public User saveUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}



}