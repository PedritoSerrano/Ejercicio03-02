package com.salesianostriana.dam.ejercicio03._2.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@ToString
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String rival;
    private LocalDateTime fecha;
    private String estadio;
    private Integer golesLocal;
    private Boolean golesVisitante;
    @Enumerated(EnumType.STRING)
    private Resultado resultado;

}
