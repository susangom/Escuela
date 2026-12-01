package com.susan.escuela.dto.Datos;


import io.swagger.v3.oas.annotations.media.Schema;

@Schema
public record DatosMaestro(
        @Schema(description = "Nombre completo del maestro", example = "Laura Martínez Martínez")
        String nombreMaestroCompleto,

        @Schema(description = "Email del maestro", example = "laura.martinez@escuela.com")
        String email,

        @Schema(description = "Telefono del maestro", example = "5551010789")
        String numeroMaestro
) {
}
