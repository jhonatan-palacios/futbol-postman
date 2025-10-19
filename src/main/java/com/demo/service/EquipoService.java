package com.demo.service;

import com.demo.model.Equipo;
import com.demo.repository.EquipoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // Indica a Spring que esta clase es un servicio
public class EquipoService {

    @Autowired // Inyecta la interfaz del Repositorio
    private EquipoRepository equipoRepository;

    // Métodos CRUD básicos para el Punto 5 (Controladores)

    // Guardar (Crear/Actualizar)
    public Equipo guardarEquipo(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    // Listar todos (Leer)
    public List<Equipo> obtenerTodos() {
        return equipoRepository.findAll();
    }


    public Equipo obtenerPorId(Integer id) {
        return equipoRepository.findById(id).orElse(null);
    }

    public void borrarPorId(Integer id) {
        equipoRepository.deleteById(id);
    }
}