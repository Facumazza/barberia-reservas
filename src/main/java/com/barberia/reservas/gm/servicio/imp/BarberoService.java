package com.barberia.reservas.gm.servicio.imp;

import com.barberia.reservas.gm.modelo.Barbero;
import com.barberia.reservas.gm.repositorio.BarberoRepository;
import com.barberia.reservas.gm.servicio.imp.BarberoService;
import com.barberia.reservas.gm.servicio.interfaces.IBarberoService;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BarberoService implements IBarberoService {

    private final BarberoRepository barberoRepository;

    public BarberoService(BarberoRepository barberoRepository) {
        this.barberoRepository = barberoRepository;
    }

    @Override
    public List<Barbero> listarTodos() {
        return barberoRepository.findAll();
    }

    @Override
    public Optional<Barbero> obtenerPorId(Integer id) {
        return barberoRepository.findById(id);
    }

    @Override
    public Barbero guardar(Barbero barbero) {
        return barberoRepository.save(barbero);
    }

    @Override
    public void eliminar(Integer id) {
        barberoRepository.deleteById(id);
    }
}

