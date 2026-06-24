package com.mx.habitaciones.dto;


import com.mx.habitaciones.dominio.Tipo;

import lombok.Data;

@Data
public class HabitacionesRequestDTO {

	private Tipo tipo;
    private Integer piso;
}
