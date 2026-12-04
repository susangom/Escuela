package com.susan.escuela.dto.Horario;

import com.susan.escuela.dto.Datos.DatosGrupo;
import com.susan.escuela.dto.Datos.DatosHorario;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record HorarioResponse(
        @Schema(description = "Id del horario")
        Long id,

        @Schema(description = "Datos Grupo")
        DatosGrupo grupo,

        @Schema(description = "Datos calificacion")
        String horario
) {

}
