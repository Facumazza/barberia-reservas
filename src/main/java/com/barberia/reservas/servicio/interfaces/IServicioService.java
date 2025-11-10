package com.barberia.reservas.servicio.interfaces;

import java.util.*;

import com.barberia.reservas.modelo.Servicio;

public interface IServicioService {
	   List<Servicio> listarTodos();
	   Optional<Servicio> obtenerPorId(Integer id);
	   Servicio guardar(Servicio servicio);
	   void eliminar(Integer id);
}
