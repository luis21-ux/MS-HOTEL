package com.mx.reservaciones.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import feign.FeignException;

@RestControllerAdvice
public class GlobalHandlerException {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> resourceNotFoundException(ResourceNotFoundException ex){
		Map<String,Object>response = new HashMap<>();
		
		response.put("timestamp", LocalDateTime.now());
		response.put("estatus", HttpStatus.NOT_FOUND.value());
		response.put("error", "Recurso no encontrado");
		response.put("message", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> validationException(MethodArgumentNotValidException ex){
		
		Map<String,Object>errores = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error ->
				errores.put(error.getField(), error.getDefaultMessage()));
		
		Map<String,Object> response = new HashMap<>();
		
		response.put("timestamp", LocalDateTime.now());
		response.put("estatus", HttpStatus.BAD_REQUEST.value());
		response.put("error", "Recurso no encontrado");
		response.put("message", ex.getMessage());
		
		return ResponseEntity.badRequest().body(response);
		
	}
	
	@ExceptionHandler(FeignException.class)
	public ResponseEntity<?> feignExceptionHandler(FeignException ex){
		
		Map<String, Object> response= new HashMap<>();
		
		response.put("timestamp", LocalDateTime.now());
		response.put("estatus", HttpStatus.NOT_FOUND.value());
		response.put("error", "Recurso no encontrado");
		response.put("message", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> exceptionHandler(Exception ex){
		
		Map<String, Object > response = new HashMap<>();
		
		response.put("timestamp", LocalDateTime.now());
		response.put("estatus", HttpStatus.INTERNAL_SERVER_ERROR.value());
		response.put("error", "Recurso no encontrado");
		response.put("message", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
	
}
