package com.susan.escuela.dto.Inscripcion;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;


@Schema(description = "Datos necesario para crear una inscripcion")
public record InscripcionRequest(

        @Schema(description = "ID de alumno", example = "1")
        @NotNull(message = "El ID del alumno es requerido")
        Long idAlumno,

        @Schema(description = "ID de grupo", example = "2")
        @NotNull(message = "El ID del grupo es requerido")
        Long idGrupo
) {
}
