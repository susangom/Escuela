package com.susan.escuela.dto.Calificacion;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Datos necesarios para crear una calificacion")
public record CalificacionRequest(
        @Schema(description = "Id de la inscripcion", example = "1")
        @NotNull(message = "El Id de la inscripcion es requerido")
        Long idInscripcion,

        @Schema(description = "Calificacion")
        BigDecimal calificacion
) {

}
