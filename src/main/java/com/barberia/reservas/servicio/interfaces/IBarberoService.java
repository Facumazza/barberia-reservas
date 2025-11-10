package com.barberia.reservas.servicio.interfaces;

import com.barberia.reservas.modelo.Barbero;
import java.util.List;
import java.util.Optional;

public interface IBarberoService {
    List<Barbero> listarTodos();
    Optional<Barbero> obtenerPorId(Integer id);
    Barbero guardar(Barbero barbero);
    void eliminar(Integer id);
}
