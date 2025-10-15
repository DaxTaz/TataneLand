package com.daxtaz.tataneland.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.daxtaz.tataneland.model.User;
import com.daxtaz.tataneland.model.UserServiceImpl;

@Controller
public class UserController {

	@Autowired
	private UserServiceImpl userService;
	
	private static final Logger logger = LoggerFactory.getLogger(UserController.class);
	
	@GetMapping("/get/{id}")
	public ResponseEntity<User> findUserById(@PathVariable Integer id) {
		logger.info("#############getId");
		Optional<User> user = userService.findUserById(id);
		return new ResponseEntity<User>(user.get(), HttpStatus.FOUND);
	}
	
}
