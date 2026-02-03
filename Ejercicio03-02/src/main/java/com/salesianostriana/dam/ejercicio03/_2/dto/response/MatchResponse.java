package com.salesianostriana.dam.ejercicio03._2.dto.response;

import com.salesianostriana.dam.ejercicio03._2.model.Partido;

import java.time.LocalDateTime;
import java.util.List;

public record MatchResponse(
        Long id,
        String rival,
        LocalDateTime fecha,
        String estadio,
        Integer golesLocal,
        Integer golesVisitante,
        String resultado
) {
}
