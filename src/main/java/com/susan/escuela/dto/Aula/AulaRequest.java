package com.susan.escuela.dto.Aula;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para crear un aula ")
public record AulaRequest(

        @Schema(description = "Nombre la aula", example = "23BA")
        @Size(max = 3, message = "El Aula debe de tener 4 caracteres minimo")
        @NotNull(message = "La aula es requerido")
        String nombre,

        @Schema(description = "Descripcion del aula", example = "El aula es de Java")
        @Size(max = 4, message = "La descripcion debe de tener entre 4 caracteres")
        @NotNull(message = "El aula es requerido")
        Integer capacidad
) {
}
