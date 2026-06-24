package com.mx.DiscoveryServer.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.DiscoveryServer.dominio.EstatusHuesped;
import com.mx.DiscoveryServer.dominio.Huesped;

public interface IHuespedDao extends JpaRepository<Huesped, Integer>{

	
	List<Huesped> findByEstatus(EstatusHuesped estatus);
	
	Optional<Huesped> findByTelefono(String telefono);
	
	Optional<Huesped> findByEmail(String email);
}
