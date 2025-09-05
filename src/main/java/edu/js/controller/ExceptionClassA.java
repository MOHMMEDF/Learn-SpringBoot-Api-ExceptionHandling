package edu.js.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.js.exception.ExceptionInfo;

@RestController
public class ExceptionClassA {
//
//	@GetMapping("/greet")
//	public ResponseEntity<String> greet(){
//		return new ResponseEntity<String>("Hello developers !.....",HttpStatus.OK);
//		
//	}
	
	//let will cause an Exception and handle by traditinal way try catch
//	@GetMapping("/greet")
//	public ResponseEntity<String> greet(){
//		try {
//			int a=100/0;
//			return new ResponseEntity<String>("Welcome developers !...",HttpStatus.OK);
//		}catch(Exception e){
//			return new ResponseEntity<String>("Something wwent wrong !....",HttpStatus.INTERNAL_SERVER_ERROR);
//		}	
//	}
//	
	@GetMapping("/greet")
	public ResponseEntity<String> greet(){
		int a=100/0;
		return new ResponseEntity<String>("Something went wrong !.......",HttpStatus.INTERNAL_SERVER_ERROR);
	}
	//now create An Api caused an exception followed by industry ,provided by spring
	//local custom exception handling
	@ExceptionHandler(value =  Exception.class)
	public ResponseEntity<ExceptionInfo> handleException(Exception e){
		ExceptionInfo info=new ExceptionInfo();
		info.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
		info.setMessage(e.getMessage());
		info.setTime(LocalDateTime.now());
		
		return new ResponseEntity<ExceptionInfo>(info,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}
//so in this whatever exception occur it will handle by this method which is created in line no 41,if we r not
//handled by try & catch ,1st priority gives to try and catch