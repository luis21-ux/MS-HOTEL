package com.mx.habitaciones.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.mx.habitaciones.dao.HabitacionDao;
import com.mx.habitaciones.dominio.Estado;
import com.mx.habitaciones.dominio.Habitaciones;
import com.mx.habitaciones.dominio.Tipo;
import com.mx.habitaciones.dto.HabitacionesRequestDTO;
import com.mx.habitaciones.dto.HabitacionesResponseDTO;
import com.mx.habitaciones.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HabitacionService {

	private final HabitacionDao dao;
	private final ModelMapper mapper;
	
	public List<HabitacionesResponseDTO> listar(){
		return dao.findAll().stream().map(h -> 
		mapper.map(h, HabitacionesResponseDTO.class)).toList();
	}
	
	public HabitacionesResponseDTO guardar (HabitacionesRequestDTO dto) {
		
		Habitaciones habitacion = mapper.map(dto, Habitaciones.class);
		
		return mapper.map(dao.save(habitacion),HabitacionesResponseDTO.class);
	}
	
	public HabitacionesResponseDTO buscar (int id) {
		Habitaciones habitacion = dao.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Habitacion no encontrada con el id " + id));
		return mapper.map(habitacion, HabitacionesResponseDTO.class);
	}
	
	public HabitacionesResponseDTO editar(int id, HabitacionesRequestDTO dto) {
		Habitaciones habitacion = dao.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Habitacion no encontrada con el id " + id));
		
		mapper.map(dto, habitacion);
		
		return mapper.map(dao.save(habitacion), HabitacionesResponseDTO.class);
	}
	
	public void eliminar(int id) {
		Habitaciones habitacion = dao.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Habitacion no encontrada con el id " + id));
		
		dao.delete(habitacion);
	}
	
	public List<HabitacionesResponseDTO> buscarTipoActivo (Tipo tipo) {
		
		List<Habitaciones> habitaciones = dao.findByTipoAndEstado(tipo, Estado.DISPONIBLE);
		if (habitaciones == null || habitaciones.isEmpty()) {
			throw new ResourceNotFoundException("No se encontraron habitaciones disponibles del tipo " + tipo);
		}

		return habitaciones.stream()
				.map(h -> mapper.map(h, HabitacionesResponseDTO.class))
				.toList();
	}
	
	@Transactional
	public void cambiarOcupada(int id) {
		Habitaciones habitacion = dao.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Habitacion no encontrada con el id " + id));
		if(habitacion.getEstado()== Estado.DISPONIBLE) {
			habitacion.setEstado(Estado.OCUPADA);
		}else {
			throw new RuntimeException("El estado tendria que estar DISPONIBLE");
		}
	}
	
	@Transactional 
	public void cambiarMantenimiento(int id){
		Habitaciones habitacion = dao.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Habitacion no encontrada con el id " + id));
		
		if(habitacion.getEstado()== Estado.OCUPADA) {
			habitacion.setEstado(Estado.MANTENIMIENTO);
		}else {
			throw new RuntimeException("El estado tendria que estar OCUPADA");
		}
	}
	
	 
	@Transactional 
	public void cambiarDisponible(int id){
	    Habitaciones habitacion = dao.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Habitacion no encontrada con el id " + id));
	    
	    // 🔹 Ajuste: permitir liberar habitación ocupada
	    if(habitacion.getEstado() == Estado.OCUPADA || habitacion.getEstado() == Estado.MANTENIMIENTO) {
	        habitacion.setEstado(Estado.DISPONIBLE);
	    } else {
	        throw new RuntimeException("El estado tendría que estar OCUPADA o MANTENIMIENTO");
	    }
	}
}

