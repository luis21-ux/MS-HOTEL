package com.mx.DiscoveryServer.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.DiscoveryServer.dao.IHuespedDao;
import com.mx.DiscoveryServer.dominio.EstatusHuesped;
import com.mx.DiscoveryServer.dominio.Huesped;
import com.mx.DiscoveryServer.dto.HuespedRequestDTO;
import com.mx.DiscoveryServer.dto.HuespedResponseDTO;
import com.mx.DiscoveryServer.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;

@Service
public class HuespedService {

    @Autowired
    private IHuespedDao dao;
    @Autowired
    private ModelMapper mapper;

    public List<HuespedResponseDTO> listar() {
        return dao.findAll().stream()
                .map(huesped -> mapper.map(huesped, HuespedResponseDTO.class)).toList();
    }

    public List<HuespedResponseDTO> listarActivos() {
        List<Huesped> huespedes = dao.findByEstatus(EstatusHuesped.ACTIVO);
        return huespedes.stream()
                .map(huesped -> mapper.map(huesped, HuespedResponseDTO.class)).toList();
    }

    public HuespedResponseDTO guardar(HuespedRequestDTO dto) {
        dao.findByTelefono(dto.getTelefono()).ifPresent(c -> {
            throw new RuntimeException("El teléfono ya existe con otro huésped");
        });

        dao.findByEmail(dto.getEmail()).ifPresent(c -> {
            throw new RuntimeException("El email ya existe con otro huésped");
        });

        Huesped huesped = mapper.map(dto, Huesped.class);
        return mapper.map(dao.save(huesped), HuespedResponseDTO.class);
    }

    public HuespedResponseDTO buscar(int id) {
        Huesped huesped = dao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Huésped no encontrado con el id: " + id));
        return mapper.map(huesped, HuespedResponseDTO.class);
    }

    public HuespedResponseDTO editar(int id, HuespedRequestDTO dto) {
        Huesped huesped = dao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El huésped con el id: " + id + " no ha sido encontrado"));

        huesped.setNombre(dto.getNombre());
        huesped.setEdad(dto.getEdad());
        huesped.setTelefono(dto.getTelefono());

        if (dto.getEmail() != null && !dto.getEmail().equalsIgnoreCase(huesped.getEmail())) {
            dao.findByEmail(dto.getEmail()).ifPresent(c -> {
                throw new RuntimeException("El email ya existe con otro huésped");
            });
            huesped.setEmail(dto.getEmail());
        }

        huesped.setTipoIdentificacion(dto.getTipoIdentificacion());

        return mapper.map(dao.save(huesped), HuespedResponseDTO.class);
    }

    public void eliminar(int id) {
        Huesped huesped = dao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Huésped no encontrado con el id " + id));
        huesped.setEstatus(EstatusHuesped.INACTIVO);
        dao.save(huesped);
    }

    @Transactional
    public void cambiarInactivo(int id) throws Exception {
        Huesped huesped = dao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Huésped no encontrado con el id " + id));

        if (EstatusHuesped.ACTIVO.equals(huesped.getEstatus())) {
            huesped.setEstatus(EstatusHuesped.INACTIVO);
            dao.save(huesped);
        } else {
            throw new Exception("El huésped ya está INACTIVO o en otro estado");
        }
    }

    @Transactional
    public void cambiarActivo(int id) throws Exception {
        Huesped huesped = dao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Huésped no encontrado con el id " + id));

        if (EstatusHuesped.INACTIVO.equals(huesped.getEstatus())) {
            huesped.setEstatus(EstatusHuesped.ACTIVO);
            dao.save(huesped);
        } else {
            throw new Exception("El huésped ya está ACTIVO o en otro estado");
        }
    }
}

