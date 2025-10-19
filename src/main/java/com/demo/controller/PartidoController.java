package com.demo.controller;

import com.demo.model.Partido;
import com.demo.service.PartidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partidos")
public class PartidoController {

    @Autowired
    private PartidoService partidoService;

    // GET: Obtener Todos
    @GetMapping
    public ResponseEntity<List<Partido>> obtenerTodos() {
        return ResponseEntity.ok(partidoService.obtenerTodos());
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Partido> obtenerPorId(@PathVariable Integer id) {
        Partido partido = partidoService.obtenerPorId(id);
        return partido != null ? ResponseEntity.ok(partido) : ResponseEntity.notFound().build();
    }

    // POST/PUT: Guardar/Actualizar
    @PostMapping
    public ResponseEntity<Partido> guardarPartido(@RequestBody Partido partido) {
        return ResponseEntity.ok(partidoService.guardarPartido(partido));
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarPorId(@PathVariable Integer id) {
        partidoService.borrarPorId(id);
        return ResponseEntity.noContent().build();
    }
}