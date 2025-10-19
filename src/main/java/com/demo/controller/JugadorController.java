package com.demo.controller;

import com.demo.model.Jugador;
import com.demo.service.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    @Autowired
    private JugadorService jugadorService;

    // GET: Obtener Todos
    @GetMapping
    public ResponseEntity<List<Jugador>> obtenerTodos() {
        return ResponseEntity.ok(jugadorService.obtenerTodos());
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Jugador> obtenerPorId(@PathVariable Integer id) {
        Jugador jugador = jugadorService.obtenerPorId(id);
        return jugador != null ? ResponseEntity.ok(jugador) : ResponseEntity.notFound().build();
    }

    // POST/PUT: Guardar/Actualizar
    @PostMapping
    public ResponseEntity<Jugador> guardarJugador(@RequestBody Jugador jugador) {
        return ResponseEntity.ok(jugadorService.guardarJugador(jugador));
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarPorId(@PathVariable Integer id) {
        jugadorService.borrarPorId(id);
        return ResponseEntity.noContent().build();
    }
}