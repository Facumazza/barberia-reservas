package com.barberia.reservas.servicio.interfaces;

import java.util.*;

import com.barberia.reservas.modelo.Reserva;

public interface IReservaService {

    List<Reserva> listarTodas();

    Optional<Reserva> obtenerPorId(Integer id);

    Reserva guardar(Reserva reserva);

    void eliminar(Integer id);
}

