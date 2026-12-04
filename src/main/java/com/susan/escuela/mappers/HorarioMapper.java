
package com.susan.escuela.mappers;

import com.susan.escuela.dto.Datos.DatosGrupo;
import com.susan.escuela.dto.Horario.HorarioRequest;
import com.susan.escuela.dto.Horario.HorarioResponse;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Horario;
import com.susan.escuela.enums.DiaSemana;
import org.springframework.stereotype.Component;

@Component
public class HorarioMapper implements CommonMapper<HorarioRequest, HorarioResponse, Horario> {

    @Override
    public Horario requestAEntidad(HorarioRequest request) {

        return request == null ? null : Horario.crear(
                DiaSemana.obtenerDiaSemanaPorDescripcion(request.dia()),
                request.horaInicio(),
                request.horaFin()
        );
    }

    public Horario requestAEntidad(HorarioRequest request, Grupo grupo) {

        if (request == null) {
            return null;
        }

        Horario horario = requestAEntidad(request);

        horario.asignarDatosGrupo(grupo);

        return horario;
    }

    @Override
    public HorarioResponse entidadAResponse(Horario horario) {

        if (horario == null) {
            return null;
        }

        Grupo grupo = horario.getGrupo();

        DatosGrupo datosGrupo = new DatosGrupo(
                grupo.getCurso().getNombre(),
                grupo.getMaestro().obtenerNombreCompleto(),
                grupo.getAula().getNombre(),
                grupo.getPeriodo()
        );

        return new HorarioResponse(
                horario.getId(),
                datosGrupo,
                horario.descripcionHorario()
        );
    }
}
