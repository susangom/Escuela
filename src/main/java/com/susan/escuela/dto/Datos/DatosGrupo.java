package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema
public record DatosGrupo(
        @Schema(description = "Nombre del curso", example = "Matematicas I")
        String curso,

        @Schema(description = "Nombre maestro completo", example = "Laura Martínez Martínez")
        String maestro,

        @Schema(description = "Nombre aula", example = "Aula 101")
        String aula,

        @Schema(description = "Periodo actual", example = "2025-01")
        String periodo
) {
}
