package com.mx.reservaciones.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReservacionRequestDTO {

    @NotNull(message = "El ID del huésped es obligatorio")
    private Integer huespedId;
    @NotNull(message = "Debe seleccionar al menos una habitación")
    private List<Integer> habitacionId;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaInicio;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaFinal;
}

