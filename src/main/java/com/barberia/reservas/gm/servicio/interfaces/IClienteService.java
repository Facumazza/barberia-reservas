package com.barberia.reservas.gm.servicio.interfaces;

import com.barberia.reservas.gm.modelo.Cliente;
import java.util.List;
import java.util.Optional;

public interface IClienteService {
    List<Cliente> listarTodos();
    Optional<Cliente> obtenerPorId(Integer id);
    Cliente guardar(Cliente cliente);
    void eliminar(Integer id);
}
