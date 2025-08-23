package com.swiftpass.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swiftpass.app.exception.UserAlreadyExistException;
import com.swiftpass.app.model.Users;
import com.swiftpass.app.service.UserService;
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
	UserService userservice;
	
	@PostMapping("/add")
	public ResponseEntity<?> addUser(@RequestBody Users u)
	{
		try 
		{

			Users user = userservice.addUser(u);
			return new ResponseEntity<Users>(user, HttpStatus.CREATED);
		} 
		catch (UserAlreadyExistException e) {
			
			return new ResponseEntity<String>("User Record Already Exist", HttpStatus.CONFLICT);
		}
	}

   


}
