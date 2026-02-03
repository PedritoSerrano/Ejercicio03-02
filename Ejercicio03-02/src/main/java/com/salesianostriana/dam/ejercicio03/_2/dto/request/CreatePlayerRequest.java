package com.salesianostriana.dam.ejercicio03._2.dto.request;

import com.salesianostriana.dam.ejercicio03._2.model.Jugador;
import com.salesianostriana.dam.ejercicio03._2.model.Posicion;

public record CreatePlayerRequest(
        String nombre,
        Integer dorsal,
        String posicion,
        Integer edad,
        String nacionalidad
) {
}
