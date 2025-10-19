package com.demo.model;

import jakarta.persistence.*;

@Entity
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEntrenador; // PK INT

    private String nombre;
    private String especialidad; // VARCHAR(100)

    // Relación N a 1 con Equipo (Clave Foránea: id_equipo)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo", nullable = false)
    private Equipo equipo;


}