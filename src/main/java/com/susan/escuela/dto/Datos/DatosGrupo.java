package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema
public record DatosGrupo(
        @Schema(description = "Nombre del curso", example = "Matematicas I")
        String nombreCurso,

        @Schema(description = "Nombre maestro completo", example = "Laura Martínez Martínez")
        String nombreCompletoMaestro,

        @Schema(description = "Nombre aula", example = "Aula 101")
        String nombreAula,

        @Schema(description = "Periodo actual", example = "2025-01")
        String periodo
) {
}
