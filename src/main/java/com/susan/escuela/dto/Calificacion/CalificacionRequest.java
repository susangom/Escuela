package com.susan.escuela.dto.Calificacion;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(description = "Datos necesarios para crear una calificacion")
public record CalificacionRequest(
        @Schema(description = "Id de la inscripcion", example = "1")
        @NotNull(message = "El Id de la inscripcion es requerido")
        @Positive(message = "El ID de la inscripcion debe ser positiva")
        Long id,

        @Schema(description = "Calificacion")
        @NotNull(message = "La calificacion es requerida")
        BigDecimal calificacion
) {

}
