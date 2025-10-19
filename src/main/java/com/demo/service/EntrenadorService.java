package com.demo.service;

import com.demo.model.Entrenador;
import com.demo.repository.EntrenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EntrenadorService {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    // POST/PUT (Crear o Actualizar)
    public Entrenador guardarEntrenador(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    // GET (Leer Todos)
    public List<Entrenador> obtenerTodos() {
        return entrenadorRepository.findAll();
    }

    // GET (Leer por ID)
    public Entrenador obtenerPorId(Integer id) {
        return entrenadorRepository.findById(id).orElse(null);
    }

    // DELETE (Borrar por ID)
    public void borrarPorId(Integer id) {
        entrenadorRepository.deleteById(id);
    }
}