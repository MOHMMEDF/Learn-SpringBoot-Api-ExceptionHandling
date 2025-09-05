package edu.js.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import edu.js.exception.UserNotFoundException;

@RestController
public class ExceptionClassB {

	@GetMapping("/message")
	public ResponseEntity<String> message(){
		int a=10/0;
		return new ResponseEntity<String>("Hello world !....",HttpStatus.OK);
	}
	
	//now will create an Api cause exception and we r handle by ,creating Own Exception class
	
	@GetMapping("/user/{id}")
	public ResponseEntity<String> findUserById(@PathVariable int id){
		if(id==1) {
			return new ResponseEntity<String>("User with given id is found",HttpStatus.FOUND);
		}
		else if(id==2) {
			return new ResponseEntity<String>("User with given id is found",HttpStatus.FOUND);
			
		}
		else {
			throw new UserNotFoundException("User with given id doesnot exist !...");
		}
	}
}
