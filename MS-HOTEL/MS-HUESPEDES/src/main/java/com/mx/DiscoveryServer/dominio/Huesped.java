package com.mx.DiscoveryServer.dominio;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import com.mx.DiscoveryServer.dominio.TipoIdentificacion;

@Entity
@Table(name="HUESPEDES_DB")
@Data
public class Huesped {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	// Información personal
	private String nombre;
	private String email;
	private Integer edad;
	private String telefono;

	// Fecha de registro
	private LocalDateTime fechaRegistro;

	
	@Enumerated(EnumType.STRING)
	private TipoIdentificacion tipoIdentificacion;

	
	@Enumerated(EnumType.STRING)
	private EstatusHuesped estatus;

	@PrePersist
	public void prePersist() {
		this.estatus = EstatusHuesped.ACTIVO;
		this.fechaRegistro = LocalDateTime.now();
	}
}
