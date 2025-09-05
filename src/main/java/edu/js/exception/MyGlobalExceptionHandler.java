package edu.js.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyGlobalExceptionHandler {

	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<ExceptionInfo> handleException(Exception e){
		ExceptionInfo info=new ExceptionInfo();
		info.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
		info.setMessage(e.getMessage());
		info.setTime(LocalDateTime.now());
		
		return new ResponseEntity<ExceptionInfo>(info,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	//now will create 1 method for UserDefined Exception
	@ExceptionHandler(value = UserNotFoundException.class)
	public ResponseEntity<ExceptionInfo> handleUserNotFoundException(UserNotFoundException e){
		ExceptionInfo info=new ExceptionInfo();
		info.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
		info.setMessage(e.getMessage());
		info.setTime(LocalDateTime.now());
		return new ResponseEntity<ExceptionInfo>(info,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}
//this class handled all the exception whatever exception coms in whole application
//1st priority is try cacth,2nd>> is local custom exception, last is global