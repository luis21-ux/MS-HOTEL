package com.mx.reservaciones.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mx.reservaciones.entity.EstadoReservacion;
import lombok.Data;

@Data
public class ReservacionResponseDTO {

    private Integer id;
    private EstadoReservacion reservacion;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fechaCreacion;
    
    private List<DetallesReservacionDTO> detalles;
    private HuespedesDTO huesped;
    private BigDecimal total;
}
