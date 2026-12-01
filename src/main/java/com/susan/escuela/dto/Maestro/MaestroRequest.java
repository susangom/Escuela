package com.susan.escuela.dto.Maestro;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;


@Schema(description = "Datos para crear Maestro")
public record MaestroRequest(

        @Schema(description = "Nombre del maestro", example = "Susana")
        @Size(max = 50, message = "El nombre debe de tener maximo 50 caracteres")
        @NotNull(message = "El nombre del maestro es requerido")
        String nombre,

        @Schema(description = "Apellido Paterno del maestro", example = "Gomez")
        @Size(max = 50, message = "El Apellido Paterno debe de tener maximo 50  caracteres")
        @NotNull(message = "El Apellido Paterno del maestro es requerido")
        String apellidoPaterno,

        @Schema(description = "Apellido Materno del maestro", example = "Delgado")
        @Size(max = 50, message = "El Apellido Materno debe de tener maximo 50  caracteres")
        @NotNull(message = "El Apellido Materno del maestro es requerido")
        String apellidoMaterno,

        @Schema(description = "Email del maestro", example = "susa@hotmail.com")
        @NotNull(message = "El email del maestro es requerido")
        @Email(message = "El email debe tener un formato valido (ejemplo@dominio.com)")
        String email,

        @Schema(description = "Telefono del maestro", example = "1234567899")
        @NotNull(message = "La Matricula del maestro es requerido")
        @Pattern(regexp = "^[0-9]{10}", message = "El telefono debe contener solo 10 dijitos")
        String telefono

) {
}
