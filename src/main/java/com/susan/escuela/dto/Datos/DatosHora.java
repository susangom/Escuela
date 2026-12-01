package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema
public record DatosHora(
        @Schema(description = "Horario")
        String horarioCompleto
) {
}
