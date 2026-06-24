package com.mx.habitaciones.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.habitaciones.dominio.Tipo;
import com.mx.habitaciones.dto.HabitacionesRequestDTO;
import com.mx.habitaciones.service.HabitacionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("habitaciones")
@RequiredArgsConstructor
public class HabitacionesController {

	private final HabitacionService service;
	
	@GetMapping
	public ResponseEntity <?> listar(){
		return ResponseEntity.ok(service.listar());
	}
	
	@PostMapping
	public ResponseEntity <?> guardar(@Valid @RequestBody HabitacionesRequestDTO dto){
		return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(dto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity <?> buscar(@PathVariable int id){
		return ResponseEntity.ok(service.buscar(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity <?> editar (@PathVariable int id, @Valid @RequestBody HabitacionesRequestDTO dto){
		return ResponseEntity.ok(service.editar(id, dto));
	}
	
	@GetMapping("/buscarTipoActivo/{tipo}")
	public ResponseEntity <?> buscarTipoActivo(@PathVariable Tipo tipo){
		return ResponseEntity.ok(service.buscarTipoActivo(tipo));
	}
	
	
	@PutMapping("ocupada/{id}")
	public ResponseEntity<?> cambiarOcupada(@PathVariable int id) {
		
		service.cambiarOcupada(id);
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("mantenimiento/{id}")
	public ResponseEntity<?> cambiarMantenimiento(@PathVariable int id) {
		
		service.cambiarMantenimiento(id);
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("disponible/{id}")
	public ResponseEntity<?> cambiarDisponible(@PathVariable int id) {
		
		service.cambiarDisponible(id);
		return ResponseEntity.noContent().build();
	}
	
	
}
