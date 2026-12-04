package com.susan.escuela.dto.Aula;

import io.swagger.v3.oas.annotations.media.Schema;


public record AulaResponse(

        @Schema(description = "ID de aula", example = "1")
        Long id,

        @Schema(description = "Nombre la aula", example = "Aula 101")
        String nombre,

        @Schema(description = "Capacidad del aula", example = "30")
        Integer capacidad
) {
}
