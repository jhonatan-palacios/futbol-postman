package com.demo.repository; // Verifica tu paquete

import com.demo.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Integer> {
    // La clave primaria (PK) de Equipo es INT
}