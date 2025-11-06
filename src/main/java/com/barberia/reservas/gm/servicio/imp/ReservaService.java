package com.barberia.reservas.gm.servicio.imp;

import org.springframework.stereotype.Service;

import com.barberia.reservas.gm.modelo.Reserva;
import com.barberia.reservas.gm.repositorio.ReservaRepository;
import com.barberia.reservas.gm.servicio.interfaces.IReservaService;

import java.util.*;

@Service
public class ReservaService implements IReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    @Override
    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }

    @Override
    public Optional<Reserva> obtenerPorId(Integer id) {
        return reservaRepository.findById(id);
    }

    @Override
    public Reserva guardar(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    @Override
    public void eliminar(Integer id) {
        reservaRepository.deleteById(id);
    }
}

