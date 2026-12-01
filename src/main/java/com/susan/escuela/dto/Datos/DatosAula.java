package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema
public record DatosAula(
        @Schema(description = "Nombre del aula", example = "Alua 101")
        String nombreAula,

        @Schema(description = "Capacidad del aula", example = "30")
        Integer capacidad
) {
}
