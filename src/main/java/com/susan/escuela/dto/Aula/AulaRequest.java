package com.susan.escuela.dto.Aula;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Datos para crear un aula ")
public record AulaRequest(

        @Schema(description = "Nombre la aula", example = "Aula 202")
        @Size(max = 30, message = "El Aula debe de tener 4 caracteres minimo")
        @NotBlank(message = "La nombre del aula es requerido")
        String nombre,

        @Schema(description = "Capacidad máxima de alumnos", example = "30")
        @NotNull(message = "La capacidad es requerida")
        @Positive(message = "La capacidad debe ser positiva")
        @Max(value = 9999, message = "La capacidad no puede ser mayor a 9999")
        Integer capacidad
) {
}
