package com.susan.escuela.dto.Curso;

import io.swagger.v3.oas.annotations.media.Schema;

public record CursoResponse(

        @Schema(description = "ID de curso", example = "1")
        Long idCurso,

        @Schema(description = "Nombre del curso", example = "Java")
        String nombre,

        @Schema(description = "Descripcion del curso", example = "El curso es de SpringBoot")
        String descripcion,

        @Schema(description = "Creditos del curso", example = "8")
        Integer creditos
) {
}
