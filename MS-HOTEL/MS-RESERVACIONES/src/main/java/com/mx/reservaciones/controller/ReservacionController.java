package com.mx.reservaciones.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.reservaciones.dto.ReservacionRequestDTO;
import com.mx.reservaciones.dto.ReservacionResponseDTO;
import com.mx.reservaciones.service.ReservacionesService;


@RestController
@RequestMapping("/reservaciones")
@RequiredArgsConstructor
public class ReservacionController {

    private final ReservacionesService service;

    
    @GetMapping
    public ResponseEntity<List<ReservacionResponseDTO>> listar() {
        List<ReservacionResponseDTO> reservaciones = service.listar();
        return ResponseEntity.ok(reservaciones);
    }

    
    @PostMapping
    public ResponseEntity<ReservacionResponseDTO> crear(@RequestBody ReservacionRequestDTO request) {
        return ResponseEntity.ok(service.crearReservacion(request));
    }

    
    @PutMapping("/{id}/procesar")
    public ResponseEntity<ReservacionResponseDTO> procesar(@PathVariable Integer id) {
        return ResponseEntity.ok(service.procesarReservacion(id));
    }

    
    @PutMapping("/{id}/pagar")
    public ResponseEntity<ReservacionResponseDTO> pagar(@PathVariable Integer id) {
        return ResponseEntity.ok(service.pagarReservacion(id));
    }

 
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<ReservacionResponseDTO> cancelar(@PathVariable Integer id) {
        return ResponseEntity.ok(service.cancelarReservacion(id));
    }
}
