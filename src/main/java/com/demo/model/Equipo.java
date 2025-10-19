package com.demo.model; // ¡VERIFICA QUE ESTE SEA TU PAQUETE!

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEquipo; // PK, INT

    private String nombre; // VARCHAR(100)
    private String ciudad; // VARCHAR(100)
    private LocalDate fundacion; // DATE

    // Relación 1 a N con Jugador
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Jugador> jugadores;

    // Relación 1 a N con Entrenador
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Entrenador> entrenadores;

    // Relación 1 a N con Partido (como local)
    @OneToMany(mappedBy = "equipoLocal", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Partido> partidosLocal;

    // Relación 1 a N con Partido (como visitante)
    @OneToMany(mappedBy = "equipoVisita", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Partido> partidosVisita;

}