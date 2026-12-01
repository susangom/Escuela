package com.susan.escuela.dto.Alumno;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Schema(description = "Datos del curso")
public record AlumnoRequest(

        @Schema(description = "Nombre del alumno", example = "Juan")
        @Size(max = 50, message = "El nombre debe de tener entre 5 y 50 caracteres")
        @NotNull(message = "El Nombre del alumno es requerido")
        String nombre,

        @Schema(description = "Apellido Paterno del alumno", example = "Gomez")
        @Size(max = 50, message = "El Apellido Paterno debe de tener entre 5 y 50 caracteres")
        @NotNull(message = "El Curso es requerido")
        String apellidoPaterno,

        @Schema(description = "Apellido Paterno del alumno", example = "Gomez")
        @Size(max = 200, message = "El Apellido Paterno debe de tener entre 5 y 50 caracteres")
        @NotNull(message = "El Curso es requerido")
        String apellidoMaterno,

        @Schema(description = "email del alumno", example = "Gomez@hotmail.com")
        @Size(max = 100, message = "El Apellido Paterno debe de tener entre 10 y 50 caracteres")
        @NotNull(message = "El Email es requerido")
        String email,

        @Schema(description = "Matricula del alumno", example = "1234567899")
        @Size(max = 10, message = "La Matricula debe de tener 10 caracteres")
        @NotNull(message = "La matricula es requerida")
        String matricula

) {}
