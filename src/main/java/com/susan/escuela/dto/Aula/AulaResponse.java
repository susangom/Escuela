package com.susan.escuela.dto.Aula;

import io.swagger.v3.oas.annotations.media.Schema;


public record AulaResponse(

        @Schema(description = "ID de aula", example = "1")
        Long idAula,

        @Schema(description = "Nombre la aula", example = "Java")
        String nombre,

        @Schema(description = "Descripcion del aula", example = "El aula es de SpringBoot")
        Integer capacidad
) {
}
