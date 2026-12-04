package com.susan.escuela.mappers;

import com.susan.escuela.dto.Calificacion.CalificacionRequest;
import com.susan.escuela.dto.Calificacion.CalificacionResponse;
import com.susan.escuela.dto.Datos.DatosAlumno;
import com.susan.escuela.dto.Datos.DatosGrupo;
import com.susan.escuela.dto.Datos.DatosInscripcion;
import com.susan.escuela.entities.Alumno;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Inscripcion;
import com.susan.escuela.entities.Calificacion;
import com.susan.escuela.utils.StringCustomUtils;
import org.springframework.stereotype.Component;

@Component
public class CalificacionMapper implements CommonMapper<CalificacionRequest, CalificacionResponse, Calificacion> {

    @Override
    public Calificacion requestAEntidad(CalificacionRequest request) {
        return null;
    }

    public Calificacion requestAEntidad(
            CalificacionRequest request,
            Inscripcion inscripcion) {

        return request == null ? null :
                Calificacion.crear(
                        inscripcion,
                        request.calificacion()
                );
    }

    @Override
    public CalificacionResponse entidadAResponse(Calificacion calificacion) {

        if (calificacion == null) {
            return null;
        }

        Inscripcion inscripcion = calificacion.getInscripcion();

        Alumno alumno = inscripcion.getAlumno();
        Grupo grupo = inscripcion.getGrupo();

        DatosAlumno datosAlumno = new DatosAlumno(
                alumno.obtenerNombreCompleto(),
                alumno.getMatricula(),
                alumno.getEmail(),
                StringCustomUtils.localDateAString(alumno.getFechaIngreso())
        );

        DatosGrupo datosGrupo = new DatosGrupo(
                grupo.getCurso().getNombre(),
                grupo.getMaestro().obtenerNombreCompleto(),
                grupo.getAula().getNombre(),
                grupo.getPeriodo()
        );

        DatosInscripcion datosInscripcion = new DatosInscripcion(
                datosAlumno,
                datosGrupo,
                StringCustomUtils.localDateAString(
                        inscripcion.getFechaInscripcion()
                )
        );

        return new CalificacionResponse(
                calificacion.getId(),
                datosInscripcion,
                calificacion.getCalificacion(),
                StringCustomUtils.localDateAString(
                        calificacion.getFechaRegistro()
                )
        );
    }
}