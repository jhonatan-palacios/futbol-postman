package com.demo.controller;

import com.demo.model.Equipo;
import com.demo.service.EquipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    @Autowired
    private EquipoService equipoService;

    // GET: Obtener Todos
    @GetMapping
    public ResponseEntity<List<Equipo>> obtenerTodos() {
        return ResponseEntity.ok(equipoService.obtenerTodos());
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Equipo> obtenerPorId(@PathVariable Integer id) {
        Equipo equipo = equipoService.obtenerPorId(id);
        return equipo != null ? ResponseEntity.ok(equipo) : ResponseEntity.notFound().build();
    }

    // POST/PUT: Guardar/Actualizar
    @PostMapping
    public ResponseEntity<Equipo> guardarEquipo(@RequestBody Equipo equipo) {
        return ResponseEntity.ok(equipoService.guardarEquipo(equipo));
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarPorId(@PathVariable Integer id) {
        equipoService.borrarPorId(id);
        return ResponseEntity.noContent().build();
    }
}