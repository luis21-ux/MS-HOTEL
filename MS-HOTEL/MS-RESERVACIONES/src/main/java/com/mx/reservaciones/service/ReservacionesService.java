package com.mx.reservaciones.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.mx.reservaciones.client.HabitacionesClient;
import com.mx.reservaciones.dao.IReservacion;
import com.mx.reservaciones.dto.DetallesReservacionDTO;
import com.mx.reservaciones.dto.HabitacionesDTO;
import com.mx.reservaciones.dto.HuespedesDTO;
import com.mx.reservaciones.dto.ReservacionRequestDTO;
import com.mx.reservaciones.dto.ReservacionResponseDTO;
import com.mx.reservaciones.entity.DetallesReservacion;
import com.mx.reservaciones.entity.EstadoReservacion;
import com.mx.reservaciones.entity.Reservacion;
import com.mx.reservaciones.exception.ReglaNegocioException;
import com.mx.reservaciones.exception.ResourceNotFoundException;

import feign.FeignException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReservacionesService {

    private final IReservacion dao;
    private final HabitacionesClient habitacionesClient;

    private final String URL_HUESPEDES = "http://localhost:8082/huespedes/";

    public List<ReservacionResponseDTO> listar() {

        RestTemplate rt = new RestTemplate();

        return dao.findAll()
                .stream()
                .map(r -> buildResponse(r, rt))
                .toList();
    }

    @Transactional
    public ReservacionResponseDTO crearReservacion(ReservacionRequestDTO request) {

        RestTemplate rt = new RestTemplate();

        HuespedesDTO huesped;

        try {
            huesped = rt.getForObject(
                    URL_HUESPEDES + request.getHuespedId(),
                    HuespedesDTO.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException("El huésped no existe");
        }

        if (!"ACTIVO".equals(huesped.getEstatus())) {
            throw new ReglaNegocioException("El huésped está INACTIVO");
        }

        Reservacion reservacion = new Reservacion();

        reservacion.setHuespedId(request.getHuespedId());
    
    /*
        reservacion.setFechaInicio(
                request.getFechaInicio() != null
                        ? request.getFechaInicio()
                        : LocalDateTime.now());

        reservacion.setFechaFinal(
                request.getFechaFinal() != null
                        ? request.getFechaFinal()
                        : LocalDateTime.now().plusDays(1));
*/
        List<DetallesReservacion> detalles = new ArrayList<>();

        BigDecimal total = BigDecimal.ZERO;

        for (Integer habitacionId : request.getHabitacionId()) {

            HabitacionesDTO habitacion;

            try {
                habitacion = habitacionesClient.buscarHabitacion(habitacionId);
            } catch (FeignException.NotFound e) {
                throw new ResourceNotFoundException(
                        "La habitación con id " + habitacionId + " no existe");
            }

            if (!"DISPONIBLE".equals(habitacion.getEstado())) {
                throw new ReglaNegocioException(
                        "La habitación con id " + habitacionId + " no está DISPONIBLE");
            }

            habitacionesClient.cambiarOcupada(habitacionId);

            /*
            
            

            detalle.setReservacion(reservacion);
            detalle.setHabitacionId(habitacionId);

            detalle.setFechaInicio(request.getFechaInicio());
            detalle.setFechaFinal(request.getFechaFinal());

            detalle.setTotalCalculado(
                    BigDecimal.valueOf(habitacion.getPrecioNoche()));
            
            */
            
            
            DetallesReservacion detalle = new DetallesReservacion();

            detalle.setReservacion(reservacion);
            detalle.setHabitacionId(habitacionId);
            
            detalle.setFechaInicio(request.getFechaInicio());
            detalle.setFechaFinal(request.getFechaFinal());
           
            detalle.setTotalCalculado(
                    BigDecimal.valueOf(habitacion.getPrecioNoche()));

            detalles.add(detalle);

            total = total.add(
                    BigDecimal.valueOf(habitacion.getPrecioNoche()));
        }

        reservacion.setDetalles(detalles);
        reservacion.setTotal(total);

        rt.put(
                URL_HUESPEDES + request.getHuespedId() + "/inactivo",
                null);

        Reservacion saved = dao.save(reservacion);

        return buildResponse(saved, rt);
    }

    @Transactional
    public ReservacionResponseDTO procesarReservacion(Integer id) {

        Reservacion reservacion = dao.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reservación no encontrada"));

        if (reservacion.getReservacion() != EstadoReservacion.REALIZADA) {
            throw new ReglaNegocioException(
                    "Solo se puede procesar una reservación REALIZADA");
        }

        reservacion.setReservacion(EstadoReservacion.PROCESADA);

        return buildResponse(
                dao.save(reservacion),
                new RestTemplate());
    }

    @Transactional
    public ReservacionResponseDTO pagarReservacion(Integer id) {

        Reservacion reservacion = dao.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reservación no encontrada"));

        if (reservacion.getReservacion() != EstadoReservacion.PROCESADA) {
            throw new ReglaNegocioException(
                    "Solo se puede pagar una reservación PROCESADA");
        }

        reservacion.setReservacion(EstadoReservacion.PAGADA);

        return buildResponse(
                dao.save(reservacion),
                new RestTemplate());
    }

    @Transactional
    public ReservacionResponseDTO cancelarReservacion(Integer id) {

        Reservacion reservacion = dao.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reservación no encontrada"));

        if (reservacion.getReservacion() == EstadoReservacion.PAGADA) {
            throw new ReglaNegocioException(
                    "No se puede cancelar una reservación PAGADA");
        }

        reservacion.setReservacion(EstadoReservacion.CANCELADA);

        for (DetallesReservacion detalle : reservacion.getDetalles()) {
            habitacionesClient.cambiarDisponible(
                    detalle.getHabitacionId());
        }

        RestTemplate rt = new RestTemplate();

        rt.put(
                URL_HUESPEDES + reservacion.getHuespedId() + "/activo",
                null);

        return buildResponse(
                dao.save(reservacion),
                rt);
    }

    private ReservacionResponseDTO buildResponse(
            Reservacion reservacion,
            RestTemplate rt) {

        ReservacionResponseDTO response =
                new ReservacionResponseDTO();

        response.setId(reservacion.getId());
        response.setFechaCreacion(reservacion.getFechaCreacion());

        response.setTotal(reservacion.getTotal());
        response.setReservacion(reservacion.getReservacion());

        HuespedesDTO huesped = rt.getForObject(
                URL_HUESPEDES + reservacion.getHuespedId(),
                HuespedesDTO.class);

        response.setHuesped(huesped);

        List<DetallesReservacionDTO> detallesDTO =
                new ArrayList<>();

        if (reservacion.getDetalles() != null) {

            for (DetallesReservacion detalle :
                    reservacion.getDetalles()) {

                HabitacionesDTO habitacion =
                        habitacionesClient.buscarHabitacion(
                                detalle.getHabitacionId());

                DetallesReservacionDTO dto =
                        new DetallesReservacionDTO();

                dto.setId(detalle.getId());
                dto.setFechaInicio(detalle.getFechaInicio());
                dto.setFechaFinal(detalle.getFechaFinal());
                dto.setTotalCalculado(detalle.getTotalCalculado());
                dto.setHabitacion(habitacion);

                detallesDTO.add(dto);
            }
        }

        response.setDetalles(detallesDTO);

        return response;
    }
}


