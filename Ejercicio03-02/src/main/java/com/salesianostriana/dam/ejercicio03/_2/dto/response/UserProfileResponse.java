package com.salesianostriana.dam.ejercicio03._2.dto.response;

import com.salesianostriana.dam.ejercicio03._2.model.Usuario;

public record UserProfileResponse(
        String username,
        String email,
        String nombreCompleto,
        String rol
) {
}
