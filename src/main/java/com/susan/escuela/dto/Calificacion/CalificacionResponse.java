package com.susan.escuela.dto.Calificacion;

import com.susan.escuela.dto.Datos.DatosAlumno;
import com.susan.escuela.dto.Datos.DatosInscripcion;
import com.susan.escuela.dto.Inscripcion.InscripcionResponse;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CalificacionResponse(
        @Schema(description = "Id de la calificacion")
        Long id,

        @Schema(description = "Inscripcion", example ="Datos de la inscripcion")
        DatosInscripcion datosInscripcion,

        @Schema(description = "Calificacion", example = "9.7")
        BigDecimal calificacion,

        @Schema(description = "Fecha registro", example = "10/10/10")
        LocalDate fechaRegistro
) {
}
