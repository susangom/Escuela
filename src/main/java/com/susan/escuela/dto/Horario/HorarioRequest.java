package com.susan.escuela.dto.Horario;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;


@Schema(description = "Datos requeridos para crear un horario")
public record HorarioRequest(
        @Schema(description = "Id de horario", example = "1")
        @NotNull(message = "El id del horario es requerido")
        Long idHorario,

        @Schema(description = "Dia del horario", example = "Lunes")
        @NotNull(message="El dia es requerido")
        String diaSemana,

        @Schema(description = "Hora inicio", example = "08:00")
        @NotNull(message="La hora de inicio es  requerida")
        String horaInicio,

        @Schema(description = "Hora fin", example = "09:00")
        @NotNull(message="La hora de fin es requerida")
        String horaFin


        ) {
}
