package com.salesianostriana.dam.ejercicio03._2.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@ToString
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int dorsal;
    @Enumerated(EnumType.STRING)
    private Posicion posicion;
    private int edad;
    private String nacionalidad;
    private int goles;
    private int partidosJugados;

}
