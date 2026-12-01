package com.susan.escuela.dto.Datos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema
public record DatosCurso(
        @Schema(description = "Nombre del curso", example = "Matematicas I")
        String nombre,

        @Schema(description = "Descripción del curso", example = "Curso de cálculo integral")
        String descripcion,

        @Schema(description = "Creditos del curso", example = "5")
        Integer creditos
) {


}
