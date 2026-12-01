package com.susan.escuela.dto.Horario;

import com.susan.escuela.dto.Datos.DatosHorario;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record HorarioResponse(
        @Schema(description = "Id del horario")
        Long id,

        @Schema(description = "Dia del horario")
        LocalDate diaSemana,

        @Schema(description = "Hora inicio horario")
        String horaInicio,

        @Schema(description = "Hora fin horario")
        String horaFin,

        @Schema(description = "Datos calificacion")
        DatosHorario datosHorario
) {

}
