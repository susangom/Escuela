package com.susan.escuela.dto.Inscripcion;

import com.susan.escuela.dto.Datos.DatosAlumno;
import com.susan.escuela.dto.Datos.DatosGrupo;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InscripcionResponse(
        @Schema(description = "Id de la inscripcion")
        Long id,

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
