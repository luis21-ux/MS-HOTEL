package com.mx.reservaciones.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="DETALLE_RESERVACION")
@Data
public class DetallesReservacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;  

    @Column(name = "FECHA_INICIO", nullable = false)
    private LocalDateTime fechaInicio;

    @Column(name = "FECHA_FINAL", nullable = false)
    private LocalDateTime fechaFinal;

    @Column(name = "TOTAL_CALCULADO", nullable = false)
    private BigDecimal totalCalculado;

    @ManyToOne
    @JoinColumn(name = "ID_RESERVACION", nullable = false) 
    private Reservacion reservacion;

    @Column(name = "HABITACION_ID", nullable = false) 
    private Integer habitacionId;
}


