package com.salesianostriana.dam.ejercicio03._2.dto.response;

import com.salesianostriana.dam.ejercicio03._2.model.Usuario;

public record LoginResponse(
        String token,
        String tipo,
        String username,
        String rol
) {
}
