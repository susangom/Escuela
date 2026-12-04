
package com.susan.escuela.dto.Horario;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Schema(description = "Datos requeridos para crear un horario")
public record HorarioRequest(

        @Schema(description = "Id de Grupo", example = "1")
        @NotNull(message = "El id del grupo es requerido")
        @Positive(message = "El id del grupo debe ser positivo")
        Long idGrupo,

        @Schema(description = "Día del horario", example = "Lunes")
        @NotBlank(message = "El día es requerido")
        String dia,

        @Schema(description = "Hora inicio", example = "08:00")
        @NotBlank(message = "La hora de inicio es requerida")
        @Pattern(
                regexp = "^([01]\\d|2[0-3]):[0-5]\\d$",
                message = "La hora de inicio debe tener formato HH:mm"
        )
        String horaInicio,

        @Schema(description = "Hora fin", example = "09:00")
        @NotBlank(message = "La hora de fin es requerida")
        @Pattern(
                regexp = "^([01]\\d|2[0-3]):[0-5]\\d$",
                message = "La hora de fin debe tener formato HH:mm"
        )
        String horaFin
) {
}
