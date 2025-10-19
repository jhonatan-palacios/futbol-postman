package com.demo.controller;

import com.demo.model.EstadisticaJugador;
import com.demo.service.EstadisticaJugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticaJugadorController {

    @Autowired
    private EstadisticaJugadorService estadisticaJugadorService;

    // GET: Obtener Todos
    @GetMapping
    public ResponseEntity<List<EstadisticaJugador>> obtenerTodas() {
        return ResponseEntity.ok(estadisticaJugadorService.obtenerTodas());
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<EstadisticaJugador> obtenerPorId(@PathVariable Integer id) {
        EstadisticaJugador estadistica = estadisticaJugadorService.obtenerPorId(id);
        return estadistica != null ? ResponseEntity.ok(estadistica) : ResponseEntity.notFound().build();
    }

    // POST/PUT: Guardar/Actualizar
    @PostMapping
    public ResponseEntity<EstadisticaJugador> guardarEstadistica(@RequestBody EstadisticaJugador estadistica) {
        return ResponseEntity.ok(estadisticaJugadorService.guardarEstadistica(estadistica));
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarPorId(@PathVariable Integer id) {
        estadisticaJugadorService.borrarPorId(id);
        return ResponseEntity.noContent().build();
    }
}