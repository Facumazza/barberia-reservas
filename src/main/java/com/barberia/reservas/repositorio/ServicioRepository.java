package com.barberia.reservas.repositorio;

import com.barberia.reservas.modelo.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
}
