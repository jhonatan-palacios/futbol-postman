package com.demo.service;

import com.demo.model.Partido;
import com.demo.repository.PartidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PartidoService {

    @Autowired
    private PartidoRepository partidoRepository;

    // POST/PUT (Crear o Actualizar)
    public Partido guardarPartido(Partido partido) {
        return partidoRepository.save(partido);
    }

    // GET (Leer Todos)
    public List<Partido> obtenerTodos() {
        return partidoRepository.findAll();
    }

    // GET (Leer por ID)
    public Partido obtenerPorId(Integer id) {
        return partidoRepository.findById(id).orElse(null);
    }

    // DELETE (Borrar por ID)
    public void borrarPorId(Integer id) {
        partidoRepository.deleteById(id);
    }
}