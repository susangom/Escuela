package com.susan.escuela.dto.Grupo;

import com.susan.escuela.dto.Datos.DatosAula;
import com.susan.escuela.dto.Datos.DatosCurso;
import com.susan.escuela.dto.Datos.DatosMaestro;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Informacion de un grupo")
public record GrupoResponse(

        @Schema(description = "ID de grupo", example = "1")
        Long id,

        @Schema(description = "curso")
        DatosCurso curso,

        @Schema(description = "maestro")
        DatosMaestro maestro,

        @Schema(description = "aula")
        DatosAula aula,

        @Schema(description = "Horarios")
        List<String> horarios,

        @Schema(description = "Periodo del curso", example = "2025-B")
        String periodo
) {
}
