package com.barberia.reservas.servicio.imp;

import org.springframework.stereotype.Service;
import java.util.*;

import com.barberia.reservas.modelo.Servicio;
import com.barberia.reservas.repositorio.ServicioRepository;
import com.barberia.reservas.servicio.interfaces.IServicioService;

@Service
public class ServicioService implements IServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioService(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @Override
    public List<Servicio> listarTodos() {
        return servicioRepository.findAll();
    }

    @Override
    public Optional<Servicio> obtenerPorId(Integer id) {
        return servicioRepository.findById(id);
    }

    @Override
    public Servicio guardar(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public void eliminar(Integer id) {
        servicioRepository.deleteById(id);
    }
}
