package com.barberia.reservas.gm.repositorio;

import com.barberia.reservas.gm.modelo.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {

    // Buscar reservas de un barbero en una fecha específica
    List<Reserva> findByBarberoIdAndFecha(Integer id, LocalDate fecha);

    // Buscar todas las reservas de un cliente
    List<Reserva> findByClienteId(Integer id);

    // Buscar todas las reservas en una fecha
    List<Reserva> findByFecha(LocalDate fecha);
}
