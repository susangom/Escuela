package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema
public record DatosHorario(
        @Schema(description = "Nombre del curso", example = "Matematicas I")
        String nombreCurso,

        @Schema(description = "Nombre del Maestro", example = "Laura Martínez Martínez")
        String nombreMaestro,

        @Schema(description = "Nombre de la aula", example = "Aula 101")
        String nombreAula,

        @Schema(description = "Periodo que cursa", example = "2025-1")
        String periodo,

        @Schema(description = "Horario asiganado", example = "Lunes 8:00 - 10:00")
        LocalDateTime diaSemana, String horaInicio, String horaFinal
) {
}
