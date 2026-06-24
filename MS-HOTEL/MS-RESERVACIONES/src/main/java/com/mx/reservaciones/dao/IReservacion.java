package com.mx.reservaciones.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.reservaciones.entity.Reservacion;

public interface IReservacion extends JpaRepository<Reservacion,Integer> {

}
