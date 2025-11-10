package com.barberia.reservas.repositorio;

import com.barberia.reservas.modelo.Barbero;
import com.barberia.reservas.modelo.Reserva;

import java.time.LocalDate;
import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BarberoRepository extends JpaRepository<Barbero, Integer> {

}
