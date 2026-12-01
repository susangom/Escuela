package com.susan.escuela.dto.Grupo;

import com.susan.escuela.dto.Aula.AulaResponse;
import com.susan.escuela.dto.Curso.CursoResponse;
import com.susan.escuela.dto.Datos.DatosAula;
import com.susan.escuela.dto.Datos.DatosCurso;
import com.susan.escuela.dto.Datos.DatosHora;
import com.susan.escuela.dto.Datos.DatosMaestro;
import com.susan.escuela.dto.Horario.HorarioResponse;
import com.susan.escuela.dto.Maestro.MaestroResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record GrupoResponse(

        @Schema(description = "ID de grupo", example = "1")
        Long idGrupo,

        @Schema(description = "curso")
        DatosCurso datosCurso,

        @Schema(description = "maestro")
        DatosMaestro datosMaestro,

        @Schema(description = "aula")
        DatosAula datosAula,

        @Schema(description = "Horario")
        List<DatosHora> datosHoras,

        @Schema(description = "Periodo del curso", example = "2025-B")
        String periodo
) {
}
