package com.zettamine.mi.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.UnexpectedTypeException;

@RestControllerAdvice
public class ValidationException {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> methodArgsEx(MethodArgumentNotValidException ex)
	{
		Map<String,String> errors = new HashMap<>();
		
		ex.getBindingResult().getAllErrors().forEach(err->
				{
					
				 errors.put(((FieldError)err).getField(), err.getDefaultMessage());
				});
		
		
		return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
		
		
		
	}
	
	@ExceptionHandler(UnexpectedTypeException.class)
	public ResponseEntity<?> methodArgsEx(UnexpectedTypeException ex)
	{
		Map<String,String> errors = new HashMap<>();
		errors.put("errors", ex.getMessage());
//		ex.getBindingResult().getAllErrors().forEach(err->
//				{
//					
//				 errors.put(((FieldError)err).getField(), err.getDefaultMessage());
//				});
		
		
		return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
		
		
	}

}
