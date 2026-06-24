package com.mx.habitaciones.dto;

import com.mx.habitaciones.dominio.Estado;
import com.mx.habitaciones.dominio.Tipo;

import lombok.Data;

@Data
public class HabitacionesResponseDTO {

	private Integer id;
    private Tipo tipo;
    private Double precioNoche;
    private Integer capacidad;
    private Estado estado;
    private Integer piso;
    private String descripcion;
}
