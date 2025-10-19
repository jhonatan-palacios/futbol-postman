package com.demo.service;

import com.demo.model.EstadisticaJugador;
import com.demo.repository.EstadisticaJugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstadisticaJugadorService {

    @Autowired
    private EstadisticaJugadorRepository estadisticaJugadorRepository;

    // POST/PUT (Crear o Actualizar)
    public EstadisticaJugador guardarEstadistica(EstadisticaJugador estadisticaJugador) {
        return estadisticaJugadorRepository.save(estadisticaJugador);
    }

    // GET (Leer Todos)
    public List<EstadisticaJugador> obtenerTodas() {
        return estadisticaJugadorRepository.findAll();
    }

    // GET (Leer por ID)
    public EstadisticaJugador obtenerPorId(Integer id) {
        return estadisticaJugadorRepository.findById(id).orElse(null);
    }

    // DELETE (Borrar por ID)
    public void borrarPorId(Integer id) {
        estadisticaJugadorRepository.deleteById(id);
    }
}