package com.barberia.reservas.gm.repositorio;

import com.barberia.reservas.gm.modelo.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
}

