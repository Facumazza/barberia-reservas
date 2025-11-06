package com.barberia.reservas.gm.repositorio;

import java.util.Optional;

import com.barberia.reservas.gm.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findByEmail(String email);
}

