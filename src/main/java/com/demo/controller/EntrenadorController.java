package com.demo.controller;

import com.demo.model.Entrenador;
import com.demo.service.EntrenadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenadores")
public class EntrenadorController {

    @Autowired
    private EntrenadorService entrenadorService;

    // GET: Obtener Todos
    @GetMapping
    public ResponseEntity<List<Entrenador>> obtenerTodos() {
        return ResponseEntity.ok(entrenadorService.obtenerTodos());
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Entrenador> obtenerPorId(@PathVariable Integer id) {
        Entrenador entrenador = entrenadorService.obtenerPorId(id);
        return entrenador != null ? ResponseEntity.ok(entrenador) : ResponseEntity.notFound().build();
    }

    // POST/PUT: Guardar/Actualizar
    @PostMapping
    public ResponseEntity<Entrenador> guardarEntrenador(@RequestBody Entrenador entrenador) {
        return ResponseEntity.ok(entrenadorService.guardarEntrenador(entrenador));
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarPorId(@PathVariable Integer id) {
        entrenadorService.borrarPorId(id);
        return ResponseEntity.noContent().build();
    }
}