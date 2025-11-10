package com.barberia.reservas.controlador;

import com.barberia.reservas.modelo.Barbero;
import com.barberia.reservas.servicio.imp.BarberoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/barberos")
@CrossOrigin(origins = "*")
public class BarberoController {

    private final BarberoService barberoService;

    public BarberoController(BarberoService barberoService) {
        this.barberoService = barberoService;
    }

    @GetMapping
    public List<Barbero> listar() {
        return barberoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Barbero obtenerPorId(@PathVariable Integer id) {
        return barberoService.obtenerPorId(id).orElse(null);
    }

    @PostMapping
    public Barbero guardar(@RequestBody Barbero barbero) {
        return barberoService.guardar(barbero);
    }

    @PutMapping("/{id}")
    public Barbero actualizar(@PathVariable Integer id, @RequestBody Barbero barbero) {
        barbero.setId(id);
        return barberoService.guardar(barbero);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        barberoService.eliminar(id);
    }
}

