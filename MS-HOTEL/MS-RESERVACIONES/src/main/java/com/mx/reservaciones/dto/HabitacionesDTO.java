package com.mx.reservaciones.dto;

import lombok.Data;

@Data
public class HabitacionesDTO {

	private Integer id;
	private String tipo;
	private Double precioNoche;
	private Integer capacidad;
	private String estado;
	private Integer piso;
	private String descripcion;

}
