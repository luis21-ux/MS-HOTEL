package com.mx.reservaciones.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class HuespedesDTO {

	private Integer id;
	private String nombre;
	private String email;
	private Integer edad;
	private String telefono;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime fechaRegistro;

	private String tipoIdentificacion;
	private String estatus;

}
