package com.mx.reservaciones.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import com.mx.reservaciones.dto.HabitacionesDTO;

@FeignClient(name = "MS-HABITACIONES", url = "http://localhost:8081")
public interface HabitacionesClient {

    
    @GetMapping("/habitaciones/{id}")
    HabitacionesDTO buscarHabitacion(@PathVariable("id") Integer habitacionId);

   
    @GetMapping("/buscarTipoActivo/{tipo}")
    HabitacionesDTO buscarTipoActivo(@PathVariable String tipo);

   
    @PutMapping("/habitaciones/ocupada/{id}")
    void cambiarOcupada(@PathVariable("id") Integer id);

    
    @PutMapping("/habitaciones/disponible/{id}")
    void cambiarDisponible(@PathVariable("id") Integer id);

    
    @PutMapping("/habitaciones/mantenimiento/{id}")
    void cambiarMantenimiento(@PathVariable("id") Integer id);
}

