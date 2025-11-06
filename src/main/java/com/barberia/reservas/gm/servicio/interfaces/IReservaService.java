package com.barberia.reservas.gm.servicio.interfaces;

import java.util.*;

import com.barberia.reservas.gm.modelo.Reserva;

public interface IReservaService {

    /**
     * Devuelve una lista con todas las reservas.
     */
    List<Reserva> listarTodas();

    /**
     * Busca una reserva por su ID.
     * @param id identificador de la reserva
     * @return Optional con la reserva si existe
     */
    Optional<Reserva> obtenerPorId(Integer id);

    /**
     * Guarda o actualiza una reserva.
     * @param reserva objeto reserva a guardar
     * @return la reserva guardada
     */
    Reserva guardar(Reserva reserva);

    /**
     * Elimina una reserva por su ID.
     * @param id identificador de la reserva
     */
    void eliminar(Integer id);
}

