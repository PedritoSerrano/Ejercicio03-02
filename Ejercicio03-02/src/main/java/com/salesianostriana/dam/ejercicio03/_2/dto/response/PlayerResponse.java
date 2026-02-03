package com.salesianostriana.dam.ejercicio03._2.dto.response;

public record PlayerResponse(
        Long id,
        String nombre,
        Integer dorsal,
        String posicion,
        Integer edad,
        String nacionalidad,
        Integer goles,
        Integer partidosJugados
) {
}
