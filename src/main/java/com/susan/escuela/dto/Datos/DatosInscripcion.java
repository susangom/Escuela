package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema
public record DatosInscripcion(

        @Schema(description = "Alumno", example = "Datos del alumno")
        DatosAlumno datosAlumno,

        @Schema(description = "Grupo", example = "Datos del grupo")
        DatosGrupo datosGrupo,

        @Schema(description = "Calificacion", example = "null")
        BigDecimal calificacion,

        @Schema(description = "Fecha de inscripcion", example = "11/02/2026")
        LocalDate fechaInscripcion

) {
}
