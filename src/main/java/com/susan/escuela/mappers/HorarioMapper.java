package com.susan.escuela.mappers;

import com.susan.escuela.dto.Datos.DatosHorario;
import com.susan.escuela.dto.Horario.HorarioRequest;
import com.susan.escuela.dto.Horario.HorarioResponse;
import com.susan.escuela.entities.Horario;
import com.susan.escuela.entities.Maestro;
import com.susan.escuela.enums.DiaSemana;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class HorarioMapper {

    public Horario requestAEntidad(HorarioRequest request, DiaSemana diaSemana) {
        return request == null
                ? null
                : Horario.crearHorario(
                        diaSemana,
                        request.horaInicio(),
                        request.horaFin()
        );

    }
    public HorarioResponse entidadAResponse(Horario horario, DatosHorario datosHorarios, Maestro maestro) {
        return horario == null
                ? null
                : new HorarioResponse(
                        horario.getId(),
                        LocalDate.now(),
                        horario.getHoraInicio(),
                        horario.getHoraFin(),
                        datosHorarios
        );
    }
}
