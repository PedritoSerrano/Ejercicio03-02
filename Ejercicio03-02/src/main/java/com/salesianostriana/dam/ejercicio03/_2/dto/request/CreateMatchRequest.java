package com.salesianostriana.dam.ejercicio03._2.dto.request;

import com.salesianostriana.dam.ejercicio03._2.model.Partido;

import java.time.LocalDateTime;

public record CreateMatchRequest(
        String rival,
        LocalDateTime fecha,
        String estadio,
        Boolean esVisitante
) {
}
