package com.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class EstadisticaJugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEstadistica;

    private Integer goles;
    private Integer asistencias;
    private Integer minutosJugados;
    private Integer tarjetasAmarillas;
    private Integer tarjetasRojas;

    // Relación Muchos a Uno con Jugador (FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_jugador", nullable = false)
    private Jugador jugador;
}