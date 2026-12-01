package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema
public record DatosAlumno(
        @Schema(description = "Nombre alumno", example = "Juan Pérez López")
        String nombreCompletoAlumno,

        @Schema(description = "Matricula alumno", example = "A2025001")
        String matricula,

        @Schema(description = "Email alumno", example = "juan.perez@alumnos.com")
        String emailAlumno,

        @Schema(description = "FechaDeIngreso", example = "10/01/202")
        String fechaIngreso
) {
}
