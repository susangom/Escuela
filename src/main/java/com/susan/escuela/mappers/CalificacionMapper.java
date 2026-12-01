package com.susan.escuela.mappers;

import com.susan.escuela.dto.Calificacion.CalificacionRequest;
import com.susan.escuela.dto.Calificacion.CalificacionResponse;
import com.susan.escuela.dto.Datos.DatosInscripcion;
import com.susan.escuela.entities.Calificacion;
import com.susan.escuela.entities.Inscripcion;
import org.springframework.stereotype.Component;


@Component
public class CalificacionMapper {
    public Calificacion requestAEntidad(CalificacionRequest request, Inscripcion inscripcion){
        return request == null
                ? null
                : Calificacion.crearCalificacion(request.idInscripcion(),inscripcion, request.calificacion());

    }
    public CalificacionResponse entidadAResponse(Calificacion calificacion, DatosInscripcion datosInscripcion){
        return calificacion == null
                ? null
                : new CalificacionResponse(
                        calificacion.getIdCalificacion(),
                        datosInscripcion,
                        calificacion.getCalificacion(),
                        calificacion.getFechaRegistro()

        );
    }
}
