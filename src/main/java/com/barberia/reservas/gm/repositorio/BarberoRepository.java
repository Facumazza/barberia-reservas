package com.barberia.reservas.gm.repositorio;

import com.barberia.reservas.gm.modelo.Barbero;
import com.barberia.reservas.gm.modelo.Reserva;

import java.time.LocalDate;
import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BarberoRepository extends JpaRepository<Barbero, Integer> {

}

