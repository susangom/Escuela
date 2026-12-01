package com.susan.escuela.mappers;

import com.susan.escuela.dto.Alumno.AlumnoRequest;
import com.susan.escuela.dto.Alumno.AlumnoResponse;
import com.susan.escuela.dto.Datos.DatosCalificacion;
import com.susan.escuela.entities.Alumno;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class AlumnoMappers {


    public Alumno requestAEntidad(AlumnoRequest request){
            return request == null
                    ? null
                    : Alumno.crearAlumno(
                            request.nombre(),
                            request.apellidoPaterno(),
                            request.apellidoMaterno(),
                            request.email(),
                            request.matricula(),
                            LocalDate.now()
            );
    }
    public AlumnoResponse entidadAResponse(Alumno alumno, List<DatosCalificacion> datosCalificacion){

        return alumno == null
                ? null
                : new AlumnoResponse(
                alumno.getIdAlumno(),
                alumno.getNombreAlumno(),
                alumno.getApellidoPaterno(),
                alumno.getApellidoMaterno(),
                alumno.getEmail(),
                alumno.getMatricula(),
                LocalDate.now(),
                datosCalificacion
                );
    }
}
