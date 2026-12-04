
package com.susan.escuela.mappers;

import com.susan.escuela.dto.Datos.DatosAlumno;
import com.susan.escuela.dto.Datos.DatosGrupo;
import com.susan.escuela.dto.Inscripcion.InscripcionRequest;
import com.susan.escuela.dto.Inscripcion.InscripcionResponse;
import com.susan.escuela.entities.Alumno;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Inscripcion;
import com.susan.escuela.entities.Calificacion;
import com.susan.escuela.utils.StringCustomUtils;
import org.springframework.stereotype.Component;

@Component
public class InscripcionMapper implements CommonMapper<InscripcionRequest, InscripcionResponse, Inscripcion> {

    @Override
    public Inscripcion requestAEntidad(InscripcionRequest request) {

        return request == null ? null : Inscripcion.crear(null, null);
    }

    public Inscripcion requestAEntidad(
            InscripcionRequest request,
            Alumno alumno,
            Grupo grupo) {

        return request == null ? null : Inscripcion.crear(alumno, grupo);
    }

    @Override
    public InscripcionResponse entidadAResponse(Inscripcion inscripcion) {

        if (inscripcion == null) {
            return null;
        }

        Alumno alumno = inscripcion.getAlumno();
        Grupo grupo = inscripcion.getGrupo();
        Calificacion calificacion = inscripcion.getCalificacion();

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

        return new InscripcionResponse(
                inscripcion.getId(),
                datosAlumno,
                datosGrupo,
                calificacion == null ? null : calificacion.getCalificacion(),
                StringCustomUtils.localDateAString(inscripcion.getFechaInscripcion())
        );
    }
}
