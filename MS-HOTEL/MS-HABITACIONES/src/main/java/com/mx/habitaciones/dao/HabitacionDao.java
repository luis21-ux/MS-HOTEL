package com.mx.habitaciones.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.habitaciones.dominio.Estado;
import com.mx.habitaciones.dominio.Habitaciones;
import com.mx.habitaciones.dominio.Tipo;

public interface HabitacionDao extends JpaRepository<Habitaciones, Integer>{
	
	List<Habitaciones> findByTipoAndEstado(Tipo tipo, Estado estado);

}
