package com.susan.escuela.mappers;

import com.susan.escuela.dto.Datos.DatosAlumno;
import com.susan.escuela.dto.Datos.DatosGrupo;
import com.susan.escuela.dto.Inscripcion.InscripcionRequest;
import com.susan.escuela.dto.Inscripcion.InscripcionResponse;
import com.susan.escuela.entities.Alumno;
import com.susan.escuela.entities.Calificacion;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Inscripcion;
import org.springframework.stereotype.Component;


@Component
public class InscripcionMapper {

    public Inscripcion requestAEntidad(InscripcionRequest request, Alumno alumno, Grupo grupo) {
        return request == null
                ? null
                : Inscripcion.crearInscripcion(
                        alumno,
                        grupo
        );

    }
    public InscripcionResponse entidadAResponse(
            Inscripcion inscripcion, DatosAlumno datosAlumno, DatosGrupo datosGrupo, Calificacion calificacion) {
        return inscripcion == null
                ? null
                : new InscripcionResponse(
                        inscripcion.getId(),
                        datosAlumno,
                        datosGrupo,
                        calificacion.getCalificacion(),
                        inscripcion.getFechaInscripcion()

        );
    }
}
