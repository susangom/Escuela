package com.susan.escuela.dto.Curso;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para crear un curso")
public record CursoRequest(

        @Schema(description = "Nombre del curso", example = "Java")
        @Size(max = 100, message = "El Curso debe de tener entre 5 y 50 caracteres")
        @NotNull(message = "El nombre del curso es requerido")
        String nombre,

        @Schema(description = "Descripcion del curso", example = "El curso es de SpringBoot")
        @Size(max = 200, message = "La descripcion debe de tener entre 5 y 200 caracteres")
        String descripcion,

        @Schema(description = "Creditos del curso", example = "8")
        @Positive(message = "Los creditos deben ser mayor a 0")
        @NotNull(message = "Los creditos del maestro es requerido")
        Integer creditos

) {
}
