package com.mx.DiscoveryServer.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.mx.DiscoveryServer.dominio.EstatusHuesped;
import com.mx.DiscoveryServer.dominio.TipoIdentificacion;

import lombok.Data;

@Data
@JsonPropertyOrder({"id", "nombre", "email", "edad", "telefono", "fechaRegistro","tipoIdentificacion", "estatus"})
public class HuespedResponseDTO {

	private Integer id;
	private String nombre;
	private String email;
	private Integer edad;
	private String telefono;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime fechaRegistro;

	private TipoIdentificacion tipoIdentificacion;
	private EstatusHuesped estatus;

}
