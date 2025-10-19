package com.demo.model; // Verifica tu paquete

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity //
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPartido;

    private LocalDate fecha;
    private String estadio;
    private Integer golesLocal;
    private Integer golesVisita;

    // Relación N a 1 con Equipo (Local) - FK equipo_local
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_local", referencedColumnName = "idEquipo", nullable = false)
    private Equipo equipoLocal;

    // Relación N a 1 con Equipo (Visitante) - FK equipo_visita
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_visita", referencedColumnName = "idEquipo", nullable = false)
    private Equipo equipoVisita;


}