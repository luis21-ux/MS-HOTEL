package com.mx.habitaciones.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> resourceNotFound(ResourceNotFoundException ex){
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Map.of("Error", ex.getMessage()));
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> validationException(MethodArgumentNotValidException ex){
		Map<String, Object> errores = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error ->{
				errores.put(error.getField(), error.getDefaultMessage());
				
		});
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> exceptionGenerica(RuntimeException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.body(Map.of("Error", ex.getMessage()));
	}
	
	
}
