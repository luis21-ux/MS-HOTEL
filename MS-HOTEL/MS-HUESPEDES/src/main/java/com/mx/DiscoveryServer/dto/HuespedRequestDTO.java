package com.mx.DiscoveryServer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import com.mx.DiscoveryServer.dominio.TipoIdentificacion;

@Data
public class HuespedRequestDTO {

	@NotBlank(message = "El nombre es un campo obligatorio")
	private String nombre;

	@NotBlank(message = "El email es un campo obligatorio")
	@Email(message = "El email no tiene un formato válido")
	private String email;

	@NotNull(message = "La edad es un campo obligatorio")
	@Min(value = 18, message = "Debe de ser mayor de edad para poder reservar")
	private Integer edad;

	@NotNull(message = "El telefono es un campo obligatorio")
	@Size(min = 10, max = 10, message = "el numero debe contener 10 digitos")
	private String telefono;

	@NotNull(message = "El tipo de identificación es obligatorio")
	private TipoIdentificacion tipoIdentificacion;

}
