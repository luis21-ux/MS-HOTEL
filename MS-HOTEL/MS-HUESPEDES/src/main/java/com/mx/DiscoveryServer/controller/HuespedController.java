package com.mx.DiscoveryServer.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.DiscoveryServer.dto.HuespedRequestDTO;
import com.mx.DiscoveryServer.service.HuespedService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("huespedes")
@RequiredArgsConstructor
public class HuespedController {

    private final HuespedService service;

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/activos")
    public ResponseEntity<?> listarActivos() {
        return ResponseEntity.ok(service.listarActivos());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody HuespedRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable int id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable int id, @Valid @RequestBody HuespedRequestDTO dto) {
        return ResponseEntity.ok(service.editar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/inactivo")
    public ResponseEntity<?> cambiarInactivo(@PathVariable int id) throws Exception {
        service.cambiarInactivo(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/activo")
    public ResponseEntity<?> cambiarActivo(@PathVariable int id) throws Exception {
        service.cambiarActivo(id);
        return ResponseEntity.noContent().build();
    }
}

