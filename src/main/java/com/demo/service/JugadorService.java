package com.demo.service;

import com.demo.model.Jugador;
import com.demo.repository.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    @Autowired
    private JugadorRepository jugadorRepository;

    // CRUD: Guardar (Crear o Actualizar)
    public Jugador guardarJugador(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    // CRUD: Obtener Todos (Leer)
    public List<Jugador> obtenerTodos() {
        return jugadorRepository.findAll();
    }

    // CRUD: Obtener por ID (Leer)
    public Jugador obtenerPorId(Integer id) {
        // Usa Optional para manejar el caso de no encontrarlo
        Optional<Jugador> jugador = jugadorRepository.findById(id);
        return jugador.orElse(null);
    }

    // CRUD: Borrar por ID (Eliminar)
    public void borrarPorId(Integer id) {
        jugadorRepository.deleteById(id);
    }
}